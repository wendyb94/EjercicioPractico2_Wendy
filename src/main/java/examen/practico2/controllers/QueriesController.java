package examen.practico2.controllers;

import examen.practico2.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/queries")
public class QueriesController {
    private final UsuarioRepository usuarios;

    public QueriesController(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @GetMapping
    public String queries(Model model) {
        model.addAttribute("usuariosActivos", usuarios.countByActivo(true));
        model.addAttribute("usuariosInactivos", usuarios.countByActivo(false));
        return "queries";
    }
}
