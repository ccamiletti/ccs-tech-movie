package nl.ccstech.movie.controller;

import lombok.RequiredArgsConstructor;
import nl.ccstech.movie.dto.MovieResponseDTO;
import nl.ccstech.movie.service.TmdbService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/tmdb")
@RequiredArgsConstructor
public class TmdbController {

    private final TmdbService tmdbService;

    @GetMapping("/movies")
    public Mono<MovieResponseDTO> getMovies(@RequestParam("page") int page) {
        return tmdbService.getMovies(page);
    }

    @GetMapping("/tv")
    public Mono<MovieResponseDTO> getTvShows(@RequestParam("page") int page) {
        return tmdbService.getTvShows(page);
    }

}
