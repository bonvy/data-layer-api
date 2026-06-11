package it.francesco.bonvecchio.fundamentals.application;

import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.fundamentals.domain.port.out.FetchFundamentalsPort;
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
class FundamentalsServiceTest {

    @Mock
    FetchFundamentalsPort fetchFundamentalsPort;

    FundamentalsService fundamentalsService;

    @BeforeEach
    void setUp() {
        fundamentalsService = new FundamentalsService(fetchFundamentalsPort);
    }

    @Test
    void fetch_short_interest_delegates_to_port() {
        var retrieveShortInterest = new RetrieveShortInterest("AAPL", 2.5,
                LocalDate.of(2026, 5, 29), 50_000_000L, 10, "ticker.asc");
        var expected = new FetchShortInterestResult.Success(List.of());
        when(fetchFundamentalsPort.fetchShortInterest(retrieveShortInterest)).thenReturn(expected);

        var result = fundamentalsService.fetchShortInterest(retrieveShortInterest);

        assertThat(result).isSameAs(expected);
        verify(fetchFundamentalsPort).fetchShortInterest(retrieveShortInterest);
    }

    @Test
    void fetch_short_volume_delegates_to_port() {
        var retrieveShortVolume = new RetrieveShortVolume("AAPL", LocalDate.of(2026, 6, 1),
                0.4, 10, "date.desc");
        var expected = new FetchShortVolumeResult.Success(List.of());
        when(fetchFundamentalsPort.fetchShortVolume(retrieveShortVolume)).thenReturn(expected);

        var result = fundamentalsService.fetchShortVolume(retrieveShortVolume);

        assertThat(result).isSameAs(expected);
        verify(fetchFundamentalsPort).fetchShortVolume(retrieveShortVolume);
    }
}
