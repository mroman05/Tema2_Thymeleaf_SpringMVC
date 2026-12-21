package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.ej4_Anuncio;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class ej4_NoticiasController {

	private List<ej4_Anuncio> anuncios = new ArrayList<>();

	@GetMapping("/")
	public String landingPage(Model model) {
		if (anuncios.isEmpty()) {
			model.addAttribute("welcome", true);
		} else {
			model.addAttribute("welcome", false);
			model.addAttribute("anuncios", anuncios);
		}
		return "ej4_inicio";
	}

	@GetMapping("/nueva-noticia")
	public String newAnnouncement(@CookieValue(value = "nombre", defaultValue = "") String nombre, Model model) {

		model.addAttribute("nombre", nombre);

		return "ej4_nuevaNoticia";
	}

	@PostMapping("/stored")
	public String insert(@RequestParam("nombre") String nombre, @RequestParam("asunto") String asunto,
			@RequestParam("descripcion") String descripcion, Model model, HttpServletResponse response) {

		Cookie cookie = new Cookie("nombre",nombre);
		cookie.setMaxAge(7 * 24 * 60 * 60);
		response.addCookie(cookie);
		ej4_Anuncio anuncio = new ej4_Anuncio(nombre, asunto, descripcion);
		anuncios.add(anuncio);
		model.addAttribute("anuncios", anuncio);

		return "ej4_stored";
	}

	@GetMapping("/noticia")
	public String announcement(@RequestParam("numAnnouncement") int numAnnouncement, Model model) {
		model.addAttribute("numAnnouncement", numAnnouncement);
		model.addAttribute("anuncio", anuncios.get(numAnnouncement));
		return "ej4_noticia";
	}

	@PostMapping("/eliminar")
	public String eliminarAnuncio(@RequestParam("numAnnouncement") int numAnnouncement, Model model) {
		anuncios.remove(numAnnouncement);
		model.addAttribute("anuncios", anuncios);
		return "ej4_eliminarNoticia";
	}
	

}
