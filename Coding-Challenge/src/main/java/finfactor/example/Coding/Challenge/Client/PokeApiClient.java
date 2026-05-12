package finfactor.example.Coding.Challenge.Client;

import com.fasterxml.jackson.databind.JsonNode;
import finfactor.example.Coding.Challenge.DTO.Pokemondto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import finfactor.example.Coding.Challenge.Exception.PokemonNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PokeApiClient {

    private final RestTemplate restTemplate;

    private static final String URL =
            "https://pokeapi.co/api/v2/pokemon/";

    public Pokemondto fetchPokemon(String name) {

        try {

            String apiUrl = URL + name;

            JsonNode response =
                    restTemplate.getForObject(apiUrl, JsonNode.class);

            List<String> abilities = new ArrayList<>();

            for (JsonNode ability : response.get("abilities")) {

                abilities.add(
                        ability.get("ability")
                                .get("name")
                                .asText()
                );
            }

            List<String> types = new ArrayList<>();

            for (JsonNode type : response.get("types")) {

                types.add(
                        type.get("type")
                                .get("name")
                                .asText()
                );
            }

            return Pokemondto.builder()
                    .name(response.get("name").asText())
                    .height(response.get("height").asInt())
                    .weight(response.get("weight").asInt())
                    .imageUrl(
                            response.get("sprites")
                                    .get("front_default")
                                    .asText()
                    )
                    .abilities(abilities)
                    .types(types)
                    .build();

        } catch (HttpClientErrorException.NotFound ex) {

            throw new PokemonNotFoundException(
                    "Pokemon not found with name: " + name
            );
        }
    }
}
