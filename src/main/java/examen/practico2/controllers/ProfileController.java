package examen.practico2.controllers;

import examen.practico2.domain.Usuario;
import examen.practico2.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    private final UsuarioRepository usuarioRepository;

    public ProfileController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public String profile(@AuthenticationPrincipal User user, Model model) {
        Usuario usuario = usuarioRepository.findByEmail(user.getUsername())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        model.addAttribute("usuario", usuario);
        model.addAttribute("title", "Perfil");

        return "profile";
    }
}
