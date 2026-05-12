package finfactor.example.Coding.Challenge.DTO;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Pokemondto {
        private String name;

        private Integer height;

        private Integer weight;

        private List<String> abilities;

        private String imageUrl;

        private List<String> types;
    }

