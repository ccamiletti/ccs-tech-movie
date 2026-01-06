package nl.ccstech.movie.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDTO {

    private final Boolean adult;
    private final String backdrop_path;
    private final List<Integer> genre_ids;
    private final int id;
    private final String original_language;
    private final String original_title;
    private final String overview;
    private final double popularity;
    private final String poster_path;
    private final String release_date;
    private final String title;
    private final Boolean video;
    private final double vote_average;
    private final int vote_count;

}
