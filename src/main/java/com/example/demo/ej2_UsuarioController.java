package com.example.demo;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ej2_UsuarioController {

    @GetMapping("/usuario")
    public String viewHomePage(Model model) {
        model.addAttribute("fecha", LocalDate.now());

        List<ej2_Usuario> listaUsuarios = Arrays.asList(
            new ej2_Usuario("Juan", "Perez", "jp@gmail.com", true),
            new ej2_Usuario("Maria", "Lopez", "ml@gmail.com", false),
            new ej2_Usuario("Beto", "Luna", "bluna@gmail.com", true)
        );

        model.addAttribute("usuarios", listaUsuarios);

        return "ej2_usuario";
    }
}