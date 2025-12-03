package examen.practico2.controllers;

import examen.practico2.domain.Rol;
import examen.practico2.service.RolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class RolesController {
    private final RolService rolService;

    public RolesController(RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("roles", rolService.listar());
        return "roles/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("rol", new Rol());
        return "roles/create";
    }

    @PostMapping
    public String create(@ModelAttribute Rol rol) {
        rolService.crear(rol);
        return "redirect:/roles";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Rol r = rolService.obtener(id).orElse(null);
        model.addAttribute("rol", r);
        return "roles/edit";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id, @ModelAttribute Rol rol) {
        rolService.actualizar(id, rol);
        return "redirect:/roles";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        rolService.eliminar(id);
        return "redirect:/roles";
    }
}
