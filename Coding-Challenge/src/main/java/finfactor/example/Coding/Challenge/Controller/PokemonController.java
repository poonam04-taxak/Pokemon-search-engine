package finfactor.example.Coding.Challenge.Controller;

import finfactor.example.Coding.Challenge.DTO.Pokemondto;
import finfactor.example.Coding.Challenge.Service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PokemonController {

    private final PokemonService pokemonService;
    @GetMapping("/{name}")
    public Pokemondto getPokemon(
            @PathVariable String name
    ) {

        if (name == null || name.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Pokemon name cannot be empty"
            );
        }

        return pokemonService.getPokemon(name);
    }
    }

