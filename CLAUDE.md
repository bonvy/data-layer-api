# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project overview

A Quarkus (Java 25) REST API that acts as a data layer for financial data. It currently fronts only the Massive (`api.massive.com`) market data API on its free tier, exposing simplified endpoints for tickers, technical indicators (SMA, EMA, RSI, MACD), aggregates (bars, daily open/close, grouped daily), market reference data (exchanges, status, holidays), corporate actions (splits, dividends), news, and fundamentals (short interest, short volume).

## Common commands

- Run in dev mode (live reload): `./mvnw quarkus:dev`
- Run tests: `./mvnw test`
- Run a single test: `./mvnw test -Dtest=ClassName#method_name`
- Package: `./mvnw package`
- Build native executable: `./mvnw package -Dnative`

The Massive API key must be available as the `MASSIVE_API_KEY` environment variable (used in `application.properties` for the `massive-api` REST client's `Authorization` header). The test profile overrides it and uses a random HTTP port, so tests need no env setup.

## Architecture

Hexagonal (ports & adapters), organized per feature under `it.francesco.bonvecchio`:

```
shared/domain                    Jackson-serializable enums shared across features
                                 (AdjustmentType, Market, Order, SeriesType, TimeSpan),
                                 each with fromString/@JsonCreator + @JsonValue
infrastructure/client/massive    MassiveApiClient (MicroProfile REST client,
                                 configKey "massive-api") + dto/{request,response}
<feature>/                       tickers, indicators, aggregates, market,
                                 corporateactions, news, fundamentals
├── domain/model                 Domain records; results are sealed interfaces with
│                                record variants (FetchTickersResult.Found/BadRequest,
│                                FetchIndicatorsResult.Success/Failure)
├── domain/port/in               Use case interface (TickersUseCase, IndicatorsUseCase)
├── domain/port/out              Outbound port (FetchTickersPort, FetchIndicatorsPort)
├── application                  Use case impl (TickersService, IndicatorsService),
│                                @ApplicationScoped, delegates to the out-port
└── infrastructure
    ├── web                      JAX-RS resource + query/response DTOs + web MapStruct
    │                            mapper; resources switch-pattern-match the sealed
    │                            result into an HTTP Response
    └── massive                  Adapter implementing the out-port; calls
                                 MassiveApiClient and maps via the massive MapStruct
                                 mapper; catches WebApplicationException and turns it
                                 into the failure result variant
```

Mappers are MapStruct interfaces with `@Mapper(componentModel = "jakarta")`, split per direction: web mappers (inbound DTOs ↔ domain) live in `infrastructure/web`, massive mappers (Massive DTOs ↔ domain) in `infrastructure/massive`. Generated `*Impl` classes are CDI beans and can also be instantiated directly (`new TickersMassiveMapperImpl()`) in unit tests.

### Adding a new indicator or feature endpoint

Follow the existing `sma`/`ema` pattern in `indicators`: add the call to `MassiveApiClient`, extend `FetchIndicatorsPort` + `IndicatorsUseCase` + the application service + the massive adapter (it routes through a shared `handleIndicators` helper taking a `Function`), and add a resource method mapping the sealed result to a `Response`.

## Testing conventions

- JUnit 5 + AssertJ + Mockito; tests mirror the main package structure (same package gives access to package-private classes).
- Test method names use snake_case (e.g. `fetch_tickers_returns_found_on_success`); lifecycle methods keep JUnit naming (`setUp`).
- Service tests mock the out-port; adapter tests mock `MassiveApiClient` and use real generated mapper impls; resource tests are `@QuarkusTest` with `@InjectMock` on the use case + RestAssured.
- When stubbing a thrown `WebApplicationException` with a mocked `Response`, construct the exception *before* the `when(...)` call (its constructor reads `response.getStatusInfo()`, which breaks in-progress stubbing) and stub `getStatusInfo()` on the mock.
