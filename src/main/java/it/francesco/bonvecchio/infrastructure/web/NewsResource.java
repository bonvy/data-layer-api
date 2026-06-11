package it.francesco.bonvecchio.infrastructure.web;

import it.francesco.bonvecchio.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.domain.model.RetrieveNews;
import it.francesco.bonvecchio.domain.port.in.NewsUseCase;
import it.francesco.bonvecchio.domain.model.Order;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;

@Path("/news")
@Produces(MediaType.APPLICATION_JSON)
class NewsResource {

    private final NewsUseCase newsUseCase;

    public NewsResource(NewsUseCase newsUseCase) {
        this.newsUseCase = newsUseCase;
    }

    @GET
    public Response getNews(@QueryParam("ticker") String ticker,
                            @QueryParam("publishedUtc") LocalDate publishedUtc,
                            @QueryParam("order") Order order,
                            @QueryParam("limit") Integer limit,
                            @QueryParam("sort") String sort) {
        var retrieveNews = new RetrieveNews(ticker, publishedUtc, order, limit, sort);
        return switch (newsUseCase.fetchNews(retrieveNews)) {
            case FetchNewsResult.Success(var articles) -> Response.ok(articles).build();
            case FetchNewsResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }
}
