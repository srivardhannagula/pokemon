package com.pokeman.demo.service;

 

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class PokemanService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String POKEAPI_BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

   
    @Cacheable(value = "pokemonDetails", key = "#name.toLowerCase()")
    public Optional<String> getPokemonDetails(String name) {
        
        System.out.println(">>> CACHE MISS: Calling external PokeAPI for: " + name);
        
        try {
            String url = POKEAPI_BASE_URL + name.toLowerCase();
             
            String jsonResponse = restTemplate.getForObject(url, String.class);
            return Optional.ofNullable(jsonResponse);
            
        } catch (HttpClientErrorException.NotFound e) {
            
            System.err.println("Pokemon not found: " + name);
            return Optional.empty();
        } catch (Exception e) {
            
            System.err.println("Error fetching details for " + name + ": " + e.getMessage());
            return Optional.empty();
        }
    }
}