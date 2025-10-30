package pe.edu.upeu.servicio;

import pe.edu.upeu.modelo.Usuario;

import java.util.List;

public interface UsuarioServicio {
    void save(Usuario usuario); //C
    List<Usuario> findAll(); //R
    Usuario update(Usuario usuario); //U
    void delete(String idUsuario); //D

    Usuario findById(String idUsuario); //Buscar
}
