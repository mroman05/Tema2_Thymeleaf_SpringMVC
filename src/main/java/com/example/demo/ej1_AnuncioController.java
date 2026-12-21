package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ej1_AnuncioController {

	@GetMapping("/nuevo-anuncio")
	public String mostrarFormulario() {
		return "ej1_nuevoAnuncio";
	}

	@PostMapping("/guardar-anuncio")
	public String guardarAnuncio(@RequestParam("nombre") String nombre, @RequestParam("asunto") String asunto,
			@RequestParam("comentario") String comentario, Model model) {

		model.addAttribute("nombre", nombre);
		model.addAttribute("asunto", asunto);
		model.addAttribute("comentario", comentario);

		return "ej1_anuncio";
	}
}
