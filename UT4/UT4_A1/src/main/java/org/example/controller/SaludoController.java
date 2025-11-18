package org.example.controller;

import org.example.service.SaludoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {
    SaludoService saludoService;

    public SaludoController(SaludoService saludoService) {
        this.saludoService = saludoService;
    }

    @GetMapping("/api/saludo")
    public String saludoSinParametro() {
        return "Hola DAM desde Spring";
    }

    @GetMapping("/api/saludo-param")
    public String saludoConParametro(@RequestParam(defaultValue = "DAM") String nombre) {
        return saludoService.crearSaludo(nombre);
    }

    @GetMapping("/api/saludo/{nombre}")
    public String saludoPath(@PathVariable String nombre) {
        return saludoService.crearSaludo(nombre);
    }

}
