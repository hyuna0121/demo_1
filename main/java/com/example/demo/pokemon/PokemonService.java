package com.example.demo.pokemon;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PokemonService {
	
	@Autowired
	private PokemonDAO pokemonDAO;
	
	public List<PokemonDTO> list() throws Exception {
		return pokemonDAO.list(); 
	}

	public PokemonDTO detail(PokemonDTO pokemon) throws Exception {
		return pokemonDAO.detail(pokemon);
	}

	public int add(PokemonDTO pokemon) throws Exception {
		return pokemonDAO.add(pokemon);
	}

	public int update(PokemonDTO pokemon) throws Exception {
		return pokemonDAO.update(pokemon);
	}

	public int delete(PokemonDTO pokemon) throws Exception {
		return pokemonDAO.delete(pokemon);
	}
	
}
