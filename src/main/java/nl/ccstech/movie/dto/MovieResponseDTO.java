package nl.ccstech.movie.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieResponseDTO {

    private int page;
    private List<MovieDTO> results;
    private int total_pages;
    private int total_results;

}
