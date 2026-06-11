package it.francesco.bonvecchio.market.domain.model;

public record Exchange(
        long id,
        String acronym,
        String name,
        String mic,
        String operatingMic,
        String participantId,
        String assetClass,
        String locale,
        String type,
        String url
) {
}
