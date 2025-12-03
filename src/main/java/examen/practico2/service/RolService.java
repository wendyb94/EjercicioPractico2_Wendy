package examen.practico2.service;

import examen.practico2.domain.Rol;
import examen.practico2.repository.RolRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolService {

    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    public List<Rol> listar() {
        return rolRepository.findAll();
    }

    public Optional<Rol> obtener(Long id) {
        return rolRepository.findById(id);
    }

    public Rol crear(Rol rol) {
        return rolRepository.save(rol);
    }

    public Rol actualizar(Long id, Rol datos) {
        Rol r = rolRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        r.setNombre(datos.getNombre());
        return rolRepository.save(r);
    }

    public void eliminar(Long id) {
        rolRepository.deleteById(id);
    }
}
