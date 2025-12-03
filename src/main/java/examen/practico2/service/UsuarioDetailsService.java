package examen.practico2.service;

import examen.practico2.domain.Usuario;
import examen.practico2.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        if (usuario.getActivo() == null || !usuario.getActivo()) { 
            throw new UsernameNotFoundException("Usuario inactivo");
        }

        return User.withUsername(usuario.getEmail())
            .password(usuario.getPassword()) 
            .roles(usuario.getRol().getNombre())
            .build();
    }
}
