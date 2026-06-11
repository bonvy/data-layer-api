# data-layer-api — Report degli endpoint, dei dati e delle analisi possibili

Il servizio è un **data layer REST per dati finanziari**: fa da facciata semplificata all'API Massive (`api.massive.com`, free tier) ed espone 20 endpoint in 7 aree. Tutti gli endpoint sono `GET`, rispondono in JSON e in caso di errore propagano lo status HTTP della sorgente (403 per dati fuori dal piano free, 404 per ticker inesistente, ecc.).

- Base URL in dev: `http://localhost:8080` (avvio con `./mvnw quarkus:dev`)
- Collection Postman pronta all'uso: `postman/core-api-finance-data.postman_collection.json`
- Le date sono in formato ISO `yyyy-MM-dd`; i timestamp in UTC (`Instant`)

---

## 1. Tickers — anagrafica degli strumenti

### `GET /tickers/search`
Parametri: `ticker`, `search` (testo libero), `market` (stocks|crypto|fx|otc|indices), `type` (es. CS, ETF), `active` (default `true`).

**Ritorna** una lista di anagrafiche sintetiche: `ticker`, `name`, `market`, `type`, `primaryExchange`, `currencyName`, `locale`, `cik` (identificativo SEC), `active`, `lastUpdatedUtc`.

**A cosa serve**: costruire e mantenere l'**universo investibile** — l'elenco dei titoli su cui far girare ogni altra analisi. Il `cik` permette di agganciare i filing SEC (10-K, 13-F) da fonti esterne.

**Analisi tipiche**: screening per mercato/tipo, censimento dei titoli attivi vs delistati, mappatura ticker→exchange.

### `GET /tickers/types`
Parametri: `assetClass`, `locale`.

**Ritorna** i tipi di strumento (`code`, `description`, `assetClass`, `locale`) — es. `CS` common stock, `ETF`, `ADRC`.

**A cosa serve**: tabella di decodifica per il campo `type` della search; filtrare l'universo per natura dello strumento (es. escludere warrant e unit dalle analisi su azioni ordinarie).

### `GET /tickers/{ticker}/overview`
Parametri: `date` (fotografia point-in-time).

**Ritorna** la scheda societaria completa: `name`, `description`, `marketCap`, `totalEmployees`, `listDate`, `sicCode`/`sicDescription` (settore), `shareClassSharesOutstanding`, `weightedSharesOutstanding`, `address`, `homepageUrl`, `branding` (logo), `compositeFigi`, `roundLot`, `delistedUtc`.

**A cosa serve**: è la fonte dei **fondamentali statici**: dimensione dell'azienda, settore, flottante.

**Analisi tipiche**: classificazione per capitalizzazione (large/mid/small cap), raggruppamento settoriale via SIC, calcolo di ratio che richiedono le azioni in circolazione (vedi correlazioni con short interest e volumi).

### `GET /tickers/{ticker}/related`
**Ritorna** `ticker` + lista `related` di simboli correlati (peer individuati da Massive su news e portafogli).

**A cosa serve**: costruire automaticamente il **peer group** di un titolo senza curarlo a mano.

**Analisi tipiche**: analisi comparativa intra-settore, candidati per pairs trading, contagio di una notizia sui concorrenti.

---

## 2. Aggregates — prezzi e volumi (OHLCV)

### `GET /aggregates/bars/{ticker}/range/{multiplier}/{timespan}/{from}/{to}`
Path: `multiplier` × `timespan` (minute|hour|day|week|month|quarter|year) definisce la granularità della candela (es. `1/day`, `5/minute`). Query: `adjusted` (default true), `sort` (asc|desc), `limit`.

**Ritorna** `BarsReport`: `ticker`, `queryCount`, `resultsCount`, `adjusted` e la lista `bars`, ognuna con `open`, `high`, `low`, `close`, `volume`, `vwap` (prezzo medio ponderato per i volumi), `timestamp`, `transactions`, `otc`.

**A cosa serve**: è la **serie storica fondamentale** — da qui derivano rendimenti, volatilità, grafici a candele, backtest.

**Analisi tipiche**: rendimenti giornalieri/mensili, volatilità storica (deviazione standard dei log-return), pattern di candele, supporti/resistenze, analisi dei volumi (conferma dei breakout), VWAP come benchmark di esecuzione.

### `GET /aggregates/bars/{ticker}/previous`
Query: `adjusted`. **Ritorna** la candela dell'ultimo giorno di trading concluso (stesso formato di cui sopra).

**A cosa serve**: snapshot rapido "com'è andata ieri" senza specificare date; utile come input corrente per dashboard e alert.

### `GET /aggregates/daily/{ticker}/{date}`
Query: `adjusted`. **Ritorna** `DailySummary`: `open`, `high`, `low`, `close`, `volume` **più `preMarket` e `afterHours`** per la data richiesta.

**A cosa serve**: è l'unico endpoint che espone i prezzi **fuori orario di contrattazione**.

**Analisi tipiche**: gap analysis (differenza tra `afterHours` di ieri / `preMarket` di oggi e l'`open`), reazione overnight a notizie pubblicate a mercati chiusi, misurazione del "gap and go" vs "gap fill".

### `GET /aggregates/grouped/{date}`
Query: `adjusted`, `includeOtc`. **Ritorna** la candela giornaliera di **tutto il mercato azionario USA** per una data (una bar per ticker).

**A cosa serve**: fotografia dell'intero mercato in una chiamata sola.

**Analisi tipiche**: **market breadth** (advance/decline: quanti titoli hanno chiuso su vs giù), distribuzione dei rendimenti di mercato, individuazione di anomalie (titoli con volume o variazione estrema), costruzione di ranking cross-section (momentum relativo).

---

## 3. Indicators — indicatori tecnici precalcolati

Tutti su path `GET /indicators/fetch/{indicatore}/{ticker}` con query comuni: `timeSpan`, `adjusted`, `seriesType` (open|high|low|close), `order`, `limit`, `expandUnderlying` (se `true` include anche le candele sottostanti usate per il calcolo).

### SMA — `/sma/{ticker}` (query aggiuntiva: `window`)
**Ritorna** coppie `timestamp` + `value` (media mobile semplice) e, opzionalmente, gli `aggregates` sottostanti.

**A cosa serve / analisi**: identificazione del **trend** e dei suoi livelli dinamici. Le finestre classiche: 50 (medio periodo) e 200 (lungo periodo). Prezzo sopra la SMA200 → regime rialzista.

### EMA — `/ema/{ticker}` (query aggiuntiva: `window`)
Come la SMA ma con peso esponenziale sulle osservazioni recenti: reagisce prima ai cambi di direzione.

**Analisi**: trend following più reattivo (EMA 12/26), trailing stop dinamici, base del MACD.

### RSI — `/rsi/{ticker}` (query aggiuntiva: `window`, classico 14)
**Ritorna** l'oscillatore 0–100.

**Analisi**: condizioni di **ipercomprato (>70) / ipervenduto (<30)**, strategie mean-reversion, divergenze prezzo/RSI (prezzo fa nuovi massimi ma RSI no → indebolimento del trend).

### MACD — `/macd/{ticker}` (query: `shortWindow`=12, `longWindow`=26, `signalWindow`=9)
**Ritorna** per ogni `timestamp` tre serie: `value` (EMA corta − EMA lunga), `signal` (EMA del value), `histogram` (value − signal).

**Analisi**: **momentum e cambi di tendenza**: incrocio value/signal come segnale operativo, istogramma che si contrae come early warning, divergenze MACD/prezzo.

---

## 4. Market — contesto operativo

### `GET /market/exchanges` (query: `assetClass`, `locale`)
**Ritorna** l'anagrafica degli exchange: `name`, `acronym`, `mic` / `operatingMic` (codici ISO 10383), `participantId`, `type`, `url`.

**A cosa serve**: decodifica del campo `primaryExchange` dei ticker; routing e normalizzazione quando si integrano più fonti dati (il MIC è la chiave standard).

### `GET /market/status`
**Ritorna** lo stato **in tempo reale**: `market` (open/closed/extended-hours), `earlyHours`/`afterHours`, `serverTime`, stato per exchange (`nasdaq`, `nyse`, `otc`), per valute (`crypto`, `fx`) e per gruppi di indici (`indicesGroups`).

**A cosa serve / analisi**: gating operativo — decidere se un prezzo ricevuto è di sessione regolare o extended; abilitare/disabilitare alert e job a seconda dello stato del mercato.

### `GET /market/holidays`
**Ritorna** le prossime festività: `date`, `exchange`, `name`, `status` (closed | early-close) e, per le chiusure anticipate, gli orari `open`/`close`.

**A cosa serve / analisi**: calendario di trading per pipeline e backtest — evitare di interpretare un giorno festivo come "dato mancante", gestire correttamente le sedute accorciate (volumi strutturalmente più bassi).

---

## 5. Corporate actions — eventi societari

### `GET /corporate-actions/splits` (query: `ticker`, `executionDate`, `adjustmentType`, `limit`, `sort`)
**Ritorna** per ogni split: `adjustmentType` (forward_split | reverse_split | stock_dividend), `executionDate`, `splitFrom`/`splitTo` (es. 1→4), `historicalAdjustmentFactor`.

**A cosa serve**: spiegare le discontinuità nelle serie storiche e **normalizzarle** quando si lavora con prezzi non aggiustati.

**Analisi tipiche**: studio dell'effetto annuncio/esecuzione split sul prezzo; il reverse split come red flag (spesso per mantenere i requisiti di listing).

### `GET /corporate-actions/dividends` (query: `ticker`, `exDividendDate`, `frequency`, `distributionType`, `limit`, `sort`)
**Ritorna** per ogni dividendo: `cashAmount`, `currency`, `declarationDate`, `exDividendDate`, `recordDate`, `payDate`, `frequency` (4 = trimestrale), `distributionType`, `splitAdjustedCashAmount`, `historicalAdjustmentFactor`.

**A cosa serve**: la storia dei dividendi del titolo, con tutte le date del ciclo.

**Analisi tipiche**: **dividend yield** (cashAmount × frequency / prezzo), continuità e crescita del dividendo (dividend growth investing), strategie di dividend capture intorno all'ex-date, calcolo del **total return** (prezzo + dividendi reinvestiti).

---

## 6. News — notizie e sentiment

### `GET /news` (query: `ticker`, `publishedUtc`, `order`, `limit`, `sort`)
**Ritorna** articoli con: `title`, `description`, `author`, `articleUrl`, `imageUrl`, `keywords`, `publishedUtc` (timestamp preciso), `tickers` citati, `publisher` (nome, homepage, logo) e soprattutto **`insights`**: per ogni ticker citato un `sentiment` (positive | negative | neutral) con `sentimentReasoning` (la motivazione testuale).

**A cosa serve**: è l'unica fonte **event-driven e qualitativa** del servizio; il sentiment è già calcolato, non serve NLP in casa.

**Analisi tipiche**: sentiment aggregato per ticker su finestra mobile (es. media a 7 giorni), frequenza delle notizie come proxy dell'attenzione del mercato, classificazione per keyword (earnings, M&A, lawsuit), confronto tra publisher.

---

## 7. Fundamentals — posizionamento ribassista

### `GET /fundamentals/short-interest` (query: `ticker`, `daysToCover`, `settlementDate`, `avgDailyVolume`, `limit`, `sort`)
**Ritorna** per data di regolamento (bimensile): `shortInterest` (azioni vendute allo scoperto e non ancora ricoperte), `avgDailyVolume`, **`daysToCover`** (shortInterest / volume medio: quanti giorni servirebbero agli short per rientrare), `settlementDate`.

**A cosa serve**: misura **strutturale** dello scetticismo del mercato su un titolo.

**Analisi tipiche**: trend dello short interest nel tempo, ranking dei titoli più shortati, days-to-cover come indicatore di vulnerabilità a squeeze (>5–8 giorni = potenziale congestione in ricopertura).

### `GET /fundamentals/short-volume` (query: `ticker`, `date`, `shortVolumeRatio`, `limit`, `sort`)
**Ritorna** per **giorno**: `shortVolume`, `totalVolume`, `shortVolumeRatio`, `exemptVolume`/`nonExemptVolume` e lo spaccato per venue (`nyseShortVolume`, `nasdaqCarteretShortVolume`, `nasdaqChicagoShortVolume`, `adfShortVolume`, ciascuno con la variante `...Exempt`).

**A cosa serve**: il **flusso** ribassista giornaliero (mentre lo short interest è lo *stock* accumulato, aggiornato ogni due settimane).

**Analisi tipiche**: spike del ratio come segnale di pressione in vendita aggressiva, divergenza flusso/prezzo, distribuzione per venue (attività ADF/dark vs exchange lit).

---

## 8. Come correlare i dati tra loro

La chiave di join è sempre **`ticker` + dimensione temporale** (`timestamp` per le serie intraday/indicatori, `date` per i dati giornalieri, `settlementDate` per lo short interest). Ricette concrete, dalla più semplice alla più composita:

### 8.1 Prezzo + medie mobili → conferma del trend
`/aggregates/bars/.../range` + `/indicators/fetch/sma` (window 50 e 200).
Incrocio SMA50 sopra SMA200 = **golden cross** (segnale rialzista di lungo periodo), sotto = **death cross**. Validare il segnale con il volume delle bars: un cross con volume sopra la media è più affidabile.

### 8.2 RSI + MACD → momentum confermato
`/rsi` + `/macd` sullo stesso `timeSpan`. Un incrocio rialzista del MACD con RSI ancora sotto 50 ha più "spazio" di salita di uno con RSI già a 70. Le **divergenze** (prezzo su, RSI/MACD giù) anticipano spesso le inversioni: servono le bars per il prezzo e gli indicatori per il confronto.

### 8.3 News + prezzi → event study
`/news` (`publishedUtc`, `insights.sentiment`) + `/aggregates/daily/{t}/{date}` (con `preMarket`/`afterHours`).
Per ogni notizia: misurare il rendimento nella finestra successiva (stesso giorno, +1g, +5g) e verificare se il sentiment dichiarato anticipa la direzione. Le notizie pubblicate **a mercati chiusi** si leggono sul gap `afterHours` → `open` del giorno dopo. Aggregando: un sentiment score settimanale per ticker da correlare con i rendimenti settimanali.

### 8.4 Short interest + short volume + RSI + news → screening short squeeze
La ricetta più composita:
1. `/fundamentals/short-interest`: `daysToCover` alto e in crescita;
2. `/tickers/{t}/overview`: `shortInterest / weightedSharesOutstanding` = **% del flottante shortato** (>15–20% è elevato);
3. `/fundamentals/short-volume`: ratio giornaliero che inizia a scendere (gli short smettono di premere);
4. `/rsi`: titolo ipervenduto o in risalita da ipervenduto;
5. `/news`: sentiment che gira positivo (catalizzatore).
Quando tutte e cinque le condizioni si allineano, il titolo è un candidato squeeze: la ricopertura forzata amplifica il rialzo.

### 8.5 Dividendi e split + prezzi → serie coerenti e total return
- `/corporate-actions/dividends` + bars: all'ex-date il prezzo apre in media più basso del `cashAmount` — da considerare in ogni backtest; sommando i dividendi ai rendimenti di prezzo si ottiene il **total return**.
- `/corporate-actions/splits` + bars **non** aggiustate (`adjusted=false`): usare `historicalAdjustmentFactor` per riallineare le serie ed evitare falsi crolli del −75% in corrispondenza di uno split 1→4.

### 8.6 Peer group + prezzi → analisi relativa e pairs trading
`/tickers/{t}/related` + bars dei peer: matrice di correlazione dei rendimenti; coppie con correlazione storica alta che divergono sono candidate per **pairs trading** (long il ritardatario, short il sopravvalutato). Con `/news`: verificare se una notizia su un titolo si propaga ai peer (spillover).

### 8.7 Grouped daily + overview → settori e market breadth
`/aggregates/grouped/{date}` (tutto il mercato) + `sicDescription`/`marketCap` dall'overview: rendimento mediano per settore, advance/decline complessivo, rotazione settoriale (quali settori guidano e quali frenano). Il breadth in deterioramento mentre l'indice sale è un classico segnale di debolezza interna.

### 8.8 Status e holidays → igiene delle pipeline
`/market/status` + `/market/holidays` non producono analisi ma le rendono corrette: niente job nei giorni `closed`, attenzione alle sedute `early-close` (volumi e indicatori distorti), distinzione tra prezzo di sessione regolare ed extended hours prima di confrontarlo con gli indicatori (calcolati sulla sessione regolare).

### Matrice riassuntiva

| ↓ correla con → | Bars | Indicators | News | Short int./vol. | Corp. actions | Overview/Related |
|---|---|---|---|---|---|---|
| **Bars** | — | conferma trend/divergenze | event study, gap overnight | divergenza flusso/prezzo | serie aggiustate, total return | pairs trading, settori |
| **Indicators** | | conferma incrociata (RSI+MACD) | timing del catalizzatore | timing dello squeeze | — | momentum relativo tra peer |
| **News** | | | — | catalizzatore squeeze | reazione ad annuncio div/split | spillover sui peer |
| **Short int./vol.** | | | | — | — | % flottante shortato |
| **Corp. actions** | | | | | — | dividend yield per settore |

---

## 9. Limiti noti

- **Free tier Massive**: bilanci, conto economico, cash flow e ratio **non** sono disponibili (richiedono piani superiori); i fundamentals si limitano a short interest/volume.
- I dati di prezzo del free tier sono **end-of-day/differiti**, non real-time: le analisi intraday vanno intese come storiche.
- La **paginazione** (`next_url`) è presente nelle risposte della sorgente ma non è esposta dagli endpoint: il dimensionamento si governa con `limit`.
- Lo short interest è pubblicato **ogni due settimane** (per `settlementDate`): correlazioni con dati giornalieri richiedono forward-fill consapevole.
