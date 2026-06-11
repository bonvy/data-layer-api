package it.francesco.bonvecchio.news.domain.model;

import it.francesco.bonvecchio.shared.domain.Order;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveNews(@Nullable String ticker,
                           @Nullable LocalDate publishedUtc,
                           @Nullable Order order,
                           @Nullable Integer limit,
                           @Nullable String sort) {
}
