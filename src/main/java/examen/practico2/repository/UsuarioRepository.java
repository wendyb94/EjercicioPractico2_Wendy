package examen.practico2.repository;

import examen.practico2.domain.Usuario;
import examen.practico2.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    List<Usuario> findByRol(Rol rol);

    List<Usuario> findByFechaCreacionBetween(LocalDateTime desde, LocalDateTime hasta);

    List<Usuario> findByEmailContainingIgnoreCaseOrNombreContainingIgnoreCase(String emailLike, String nombreLike);

    long countByActivo(boolean activo);

    List<Usuario> findAllByOrderByFechaCreacionDesc();

    @Query("select u from Usuario u where lower(u.email) like lower(concat('%', :term, '%')) or lower(u.nombre) like lower(concat('%', :term, '%'))")
    List<Usuario> searchByTerm(String term);
}
