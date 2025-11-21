package com.example.demo.pokemon;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.board.BoardService;

@Controller
@RequestMapping("/pokemon/*")
public class PokemonController {
	
	@Autowired
	private PokemonService pokemonService;
	
	@GetMapping("list")
	public void list(Model model) throws Exception {
		List<PokemonDTO> pokemonList = pokemonService.list();
		
		model.addAttribute("pokemonList", pokemonList);
	}
	
	@GetMapping("detail")
	public void detail(PokemonDTO pokemon, Model model) throws Exception {
		pokemon = pokemonService.detail(pokemon);
		
		model.addAttribute("pokemon", pokemon);
	}
	
	@GetMapping("add")
	public String add(Model model) {
		model.addAttribute("type", "Add");
		
		return "/pokemon/form";
	}
	
	@PostMapping("add")
	public String add(PokemonDTO pokemon, Model model) throws Exception {
		int result = pokemonService.add(pokemon);
		
		String msg = "포켓몬 등록 실패";
		String path = "./list";
		if (result > 0) {
			msg = "포켓몬 등록 성공";
			path = "./detail?num=" + pokemon.getNum();
		}
		
		model.addAttribute("msg", msg);
		model.addAttribute("path", path);
		
		return "commons/result";
	}
	
	@GetMapping("update")
	public String update(PokemonDTO pokemon, Model model) throws Exception {
		pokemon = pokemonService.detail(pokemon);
		
		model.addAttribute("type", "Update");
		model.addAttribute("pokemon", pokemon);
		
		return "/pokemon/form";
	}
	
	@PostMapping("update")
	public String updateProc(PokemonDTO pokemon, Model model) throws Exception {
		int result = pokemonService.update(pokemon);
		
		String msg = "포켓몬 수정 실패";
		if (result > 0) {
			msg = "포켓몬 수정 성공";
		}
		
		model.addAttribute("msg", msg);
		model.addAttribute("path", "./detail?num=" + pokemon.getNum());
		
		return "commons/result";
	}
	
	@PostMapping("delete") 
	public String delete(PokemonDTO pokemon, Model model) throws Exception {
		int result = pokemonService.delete(pokemon);
		
		String msg = "포켓몬 삭제 실패";
		String path = "./detail?num=" + pokemon.getNum();
		
		if (result > 0) {
			msg = "포켓몬 삭제 성공";
			path = "./list";
		}
		
		model.addAttribute("msg", msg);
		model.addAttribute("path", path);
		
		return "commons/result";
	}
}
