package pe.edu.upeu.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.modelo.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
}

