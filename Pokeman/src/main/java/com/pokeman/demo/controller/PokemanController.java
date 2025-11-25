package com.pokeman.demo.controller;

 

import com.pokeman.demo.service.PokemanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pokemon")
 
@CrossOrigin(origins = "http://localhost:3000") 
public class PokemanController {

    private final PokemanService pokemonService;

    @Autowired
    public PokemanController(PokemanService pokemonService) {
        this.pokemonService = pokemonService;
    }

   
    @GetMapping(value = "/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getPokemon(@PathVariable String name) {
        
         
        if (name == null || name.trim().isEmpty()) {
            return new ResponseEntity<>("Pokemon name must be provided.", HttpStatus.BAD_REQUEST);
        }
        
        return pokemonService.getPokemonDetails(name)
                
                .map(details -> new ResponseEntity<>(details, HttpStatus.OK))
               
                .orElseGet(() -> new ResponseEntity<>("Pokemon '" + name + "' not found.", HttpStatus.NOT_FOUND));
    }
}