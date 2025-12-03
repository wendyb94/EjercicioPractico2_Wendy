package examen.practico2.service;

import examen.practico2.domain.Usuario;
import examen.practico2.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public void actualizar(Long id, Usuario datos) {
        Usuario u = usuarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        u.setNombre(datos.getNombre());
        u.setApellido(datos.getApellido());
        u.setEmail(datos.getEmail());
        u.setRol(datos.getRol());
        u.setActivo(datos.getActivo());
        usuarioRepository.save(u);
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
