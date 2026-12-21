package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ej3_EnlacesController {

	@GetMapping("/enlaces")
	public String mostrarEnlaces() {
		return "ej3_enlaces";
	}

	@GetMapping("/procesar-enlace")
	public String procesarEnlace(@RequestParam("nenlace") int nenlace, Model model) {
		model.addAttribute("numero", nenlace);
		return "ej3_resultado";
	}
}