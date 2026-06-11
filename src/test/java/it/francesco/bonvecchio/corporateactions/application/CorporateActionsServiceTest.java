package it.francesco.bonvecchio.corporateactions.application;

import it.francesco.bonvecchio.corporateactions.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.corporateactions.domain.port.out.FetchCorporateActionsPort;
import it.francesco.bonvecchio.shared.domain.AdjustmentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CorporateActionsServiceTest {

    @Mock
    FetchCorporateActionsPort fetchCorporateActionsPort;

    CorporateActionsService corporateActionsService;

    @BeforeEach
    void setUp() {
        corporateActionsService = new CorporateActionsService(fetchCorporateActionsPort);
    }

    @Test
    void fetch_splits_delegates_to_port() {
        var retrieveSplits = new RetrieveSplits("AAPL", LocalDate.of(2026, 1, 2),
                AdjustmentType.FORWARD_SPLIT, 100, "execution_date.desc");
        var expected = new FetchSplitsResult.Success(List.of());
        when(fetchCorporateActionsPort.fetchSplits(retrieveSplits)).thenReturn(expected);

        var result = corporateActionsService.fetchSplits(retrieveSplits);

        assertThat(result).isSameAs(expected);
        verify(fetchCorporateActionsPort).fetchSplits(retrieveSplits);
    }

    @Test
    void fetch_dividends_delegates_to_port() {
        var retrieveDividends = new RetrieveDividends("AAPL", LocalDate.of(2026, 2, 10),
                4, "regular", 100, "ex_dividend_date.desc");
        var expected = new FetchDividendsResult.Success(List.of());
        when(fetchCorporateActionsPort.fetchDividends(retrieveDividends)).thenReturn(expected);

        var result = corporateActionsService.fetchDividends(retrieveDividends);

        assertThat(result).isSameAs(expected);
        verify(fetchCorporateActionsPort).fetchDividends(retrieveDividends);
    }
}
