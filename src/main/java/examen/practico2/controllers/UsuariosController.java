package examen.practico2.controllers;

import examen.practico2.domain.Usuario;
import examen.practico2.repository.RolRepository;
import examen.practico2.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/users")
public class UsuariosController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepo;

    public UsuariosController(UsuarioService usuarioService, RolRepository rolRepo) {
        this.usuarioService = usuarioService;
        this.rolRepo = rolRepo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", usuarioService.listar());
        return "users/list";
    }

    @GetMapping("/edit/{id}")
    public String editarUsuario(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolRepo.findAll());
        return "users/edit";
    }

    @PostMapping("/edit/{id}")
    public String actualizarUsuario(@PathVariable Long id, Usuario usuario) {
        usuarioService.actualizar(id, usuario);
        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String eliminarUsuario(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        usuarioService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado correctamente");
        return "redirect:/users";
    }

}
