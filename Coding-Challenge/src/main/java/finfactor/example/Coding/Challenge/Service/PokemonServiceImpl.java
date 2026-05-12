package finfactor.example.Coding.Challenge.Service;

import finfactor.example.Coding.Challenge.Client.PokeApiClient;
import finfactor.example.Coding.Challenge.DTO.Pokemondto;
import org.springframework.beans.factory.annotation.Value;
import lombok.RequiredArgsConstructor;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class PokemonServiceImpl implements PokemonService{
    private final PokeApiClient pokeApiClient;
    private final RedisTemplate<String, Object>
            redisTemplate;
    @Value("${pokemon.cache.ttl}")
    private long cacheTtl;

    @Override
    public Pokemondto getPokemon(String name) {
        String cacheKey =
                "pokemon:" + name.toLowerCase();

        Pokemondto cachedPokemon =
                (Pokemondto)
                        redisTemplate.opsForValue()
                                .get(cacheKey);

        if (cachedPokemon != null) {

            System.out.println(
                    "Fetching from Redis cache"
            );

            return cachedPokemon;
        }

        System.out.println(
                "Fetching from external API"
        );






        Pokemondto pokemon =
                pokeApiClient.fetchPokemon(name);

        redisTemplate.opsForValue().set(
                cacheKey,
                pokemon,
                cacheTtl,
                TimeUnit.MINUTES
        );

        return pokemon;
    }
    }

