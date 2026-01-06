package nl.ccstech.movie.service;

import lombok.RequiredArgsConstructor;
import nl.ccstech.movie.dto.MovieResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class TmdbService {

    private final WebClient webClient;

    public Mono<MovieResponseDTO> getMovies(int page) {
        return webClient.get()
                .uri("/movie?page=" + page)
                .accept(MediaType.APPLICATION_JSON)
                .exchangeToMono(this::logTraceResponse);
    }

    public Mono<MovieResponseDTO> getTvShows(int page) {
        return webClient.get()
                .uri("/tv?page=" + page)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(MovieResponseDTO.class);
    }

    private Mono<MovieResponseDTO> logTraceResponse(ClientResponse response) {
        return HttpStatus.OK.equals(response.statusCode())
                ? response.bodyToMono(MovieResponseDTO.class)
                : response.createException().flatMap(Mono::error);
    }

}
