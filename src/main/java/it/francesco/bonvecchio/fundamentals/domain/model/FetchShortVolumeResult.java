package it.francesco.bonvecchio.fundamentals.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchShortVolumeResult {

    record Success(List<ShortVolume> shortVolumes) implements FetchShortVolumeResult {}
    record Failure(String message, Response.Status status) implements FetchShortVolumeResult {}
}
