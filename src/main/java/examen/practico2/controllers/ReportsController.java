package examen.practico2.controllers;

import examen.practico2.service.UsuarioService;
import examen.practico2.repository.RolRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/reports")
public class ReportsController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepo;

    public ReportsController(UsuarioService usuarioService, RolRepository rolRepo) {
        this.usuarioService = usuarioService;
        this.rolRepo = rolRepo;
    }

    @GetMapping
    public String reports(Model model) {
        model.addAttribute("mensaje", "Reportes del profesor");

        // Estadísticas básicas
        model.addAttribute("totalUsuarios", usuarioService.listar().size());
        model.addAttribute("usuariosActivos", usuarioService.listar().stream().filter(u -> u.getActivo()).count());
        model.addAttribute("usuariosInactivos", usuarioService.listar().stream().filter(u -> !u.getActivo()).count());
        model.addAttribute("totalRoles", rolRepo.findAll().size());

        // Usuarios por rol
        List<Map<String, Object>> usuariosPorRol = rolRepo.findAll().stream()
            .map(r -> {
                Map<String, Object> m = new HashMap<>();
                m.put("rol", r.getNombre());
                m.put("cantidad", usuarioService.listar().stream()
                    .filter(u -> u.getRol() != null && u.getRol().getId().equals(r.getId()))
                    .count());
                return m;
            }).toList();

        model.addAttribute("usuariosPorRol", usuariosPorRol);

        return "reports";
    }
}
