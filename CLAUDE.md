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

Hexagonal (ports & adapters), organized layer-first under `it.francesco.bonvecchio` —
a single `domain`/`application`/`infrastructure` tree shared by all features (tickers,
indicators, aggregates, market, corporate actions, news, fundamentals):

```
domain
├── model                        All domain records, commands (Retrieve*/Search*) and
│                                sealed result interfaces with record variants
│                                (FetchTickersResult.Found/BadRequest, everything else
│                                Fetch*Result.Success/Failure), plus the Jackson-
│                                serializable enums (AdjustmentType, Market, Order,
│                                SeriesType, TimeSpan), each with fromString/
│                                @JsonCreator + @JsonValue
└── port
    ├── in                       Use case interfaces (*UseCase, one per feature)
    └── out                      Outbound ports (Fetch*Port, one per feature)
application                      Use case impls (*Service), @ApplicationScoped,
                                 delegate to the out-port
infrastructure
├── client/massive               MassiveApiClient (MicroProfile REST client,
│                                configKey "massive-api") + dto/{request,response}
├── web                          JAX-RS resources + query DTOs (web/dto) + web
│                                MapStruct mappers; resources switch-pattern-match
│                                the sealed result into an HTTP Response
└── massive                      Adapters implementing the out-ports; call
                                 MassiveApiClient and map via the massive MapStruct
                                 mappers; catch WebApplicationException and turn it
                                 into the failure result variant
```

Mappers are MapStruct interfaces with `@Mapper(componentModel = "jakarta")`, split per direction: web mappers (inbound DTOs ↔ domain) live in `infrastructure/web`, massive mappers (Massive DTOs ↔ domain) in `infrastructure/massive`. Generated `*Impl` classes are CDI beans and can also be instantiated directly (`new TickersMassiveMapperImpl()`) in unit tests.

### Adding a new endpoint

No new packages — add classes into the existing layer packages. Follow the existing pattern (e.g. `sma`/`ema` indicators): add request/response DTOs and the call to `MassiveApiClient` (`infrastructure/client/massive`), domain records + sealed result in `domain/model`, extend (or add) the use case in `domain/port/in` and the port in `domain/port/out`, the service in `application`, the adapter + MapStruct mapper in `infrastructure/massive`, and a resource method in `infrastructure/web` mapping the sealed result to a `Response`.

## Testing conventions

- JUnit 5 + AssertJ + Mockito; tests mirror the main package structure (same package gives access to package-private classes).
- Test method names use snake_case (e.g. `fetch_tickers_returns_found_on_success`); lifecycle methods keep JUnit naming (`setUp`).
- Service tests mock the out-port; adapter tests mock `MassiveApiClient` and use real generated mapper impls; resource tests are `@QuarkusTest` with `@InjectMock` on the use case + RestAssured.
- When stubbing a thrown `WebApplicationException` with a mocked `Response`, construct the exception *before* the `when(...)` call (its constructor reads `response.getStatusInfo()`, which breaks in-progress stubbing) and stub `getStatusInfo()` on the mock.
