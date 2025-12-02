package org.ut4.gymmanager.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.ut4.gymmanager.model.GrupoMuscular;
import org.ut4.gymmanager.service.GrupoMuscularService;

import java.util.List;

@Controller
public class GrupoMuscularWebController {
    private GrupoMuscularService grupoMuscularService;

    public GrupoMuscularWebController(GrupoMuscularService grupoMuscularService) {
        this.grupoMuscularService = grupoMuscularService;
    }

    @GetMapping("/web/grupos")
    public String listadoGrupoMuscular(Model model) {
        List<GrupoMuscular> grupos = grupoMuscularService.listarTodos();
        model.addAttribute("gruposMusculares", grupos);
        return "grupos-list";
    }

    @GetMapping("/web/grupos/nuevo")
    public String formularioGrupos(Model model) {
        GrupoMuscular grupoMuscular = new GrupoMuscular();
        model.addAttribute("grupoMuscular", grupoMuscular);
        return "grupoMuscular-formulario";
    }

    @PostMapping("/web/grupos/nuevo")
    public String postFormularioGrupos (@ModelAttribute("grupoMuscular") GrupoMuscular grupoMuscular, Model model) {
        grupoMuscularService.guardar(grupoMuscular);
        model.addAttribute("grupoMuscular", grupoMuscular);
        return "grupoMuscular-insertado";
    }

}
