# Session Handoff — Free-tier Massive API endpoints

Date: 2026-06-11 (session started 2026-06-10)

## Status: ALL 8 PHASES COMPLETE ✅

127/127 tests green (`./mvnw test`, BUILD SUCCESS). All free-tier Massive endpoints are implemented:

| Phase | Content |
|---|---|
| 1 ✅ | `SmaValue`→`IndicatorValue` rename + RSI `/indicators/fetch/rsi/{ticker}` |
| 2 ✅ | MACD `/indicators/fetch/macd/{ticker}` |
| 3 ✅ | `aggregates`: custom bars, previous day, daily open/close, grouped daily |
| 4 ✅ | tickers extension: overview, types, related companies |
| 5 ✅ | `market`: `GET /market/exchanges`, `/market/status`, `/market/holidays` (+ 19 tests) |
| 6 ✅ | `corporateactions`: `GET /corporate-actions/splits`, `/corporate-actions/dividends`; shared enum `AdjustmentType` |
| 7 ✅ | `news`: `GET /news` (nested publisher/insights, `published_utc`→`Instant`) |
| 8 ✅ | `fundamentals`: `GET /fundamentals/short-interest`, `/fundamentals/short-volume` |

CLAUDE.md project overview and feature list updated to match.

## Remaining / next steps

- **Everything is uncommitted on `main`** (including the earlier hexagonal refactor that predates this session). Suggest splitting into commits per phase/feature when committing.
- `GreetingResource.java` + `GreetingResourceTest` (the `/hello` Quarkus scaffolding) still exist in the working tree even though the resource shows as deleted in the git index — decide whether to keep or drop both before committing.
- Optional: pagination (`next_url`) is not exposed anywhere; could be a future feature.

## Key decisions (carried through phases 5–8)

- Failure style: sealed `Success(payload)` / `Failure(String message, Response.Status status)`; adapter catches `WebApplicationException` → `getStatusInfo().toEnum()`.
- Resources serialize domain records directly; no web response DTOs.
- Web mappers only when query DTO + path params must be combined; otherwise commands built inline with `new` (all of phases 6–8 build inline — no web mappers).
- Adapter→client query params go through massive request param DTOs (`@BeanParam`, public fields + getters); domain command → request DTO mapped by the massive MapStruct mapper (`default String mapDate(LocalDate)` for dates).
- Dates: domain `LocalDate`/`Instant`, Massive DTOs `String`; `sort` params are plain `String` (e.g. `execution_date.desc`); sentiment kept as `String`.
- Enums as web query params work via the `fromString` static factory (e.g. `adjustmentType=forward_split`, `order=desc`).
