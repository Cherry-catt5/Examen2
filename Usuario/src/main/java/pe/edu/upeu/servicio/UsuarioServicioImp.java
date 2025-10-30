package pe.edu.upeu.servicio;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upeu.modelo.Usuario;
import pe.edu.upeu.repositorio.UsuarioRepository;

import java.util.List;

@Service
public class UsuarioServicioImp implements UsuarioServicio {
    @Autowired
    UsuarioRepository usuarioRepository;

    @Override
    public void save(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario update(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public void delete(String idUsuario) {
        usuarioRepository.deleteById(idUsuario);
    }

    @Override
    public Usuario findById(String idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow();
    }

}
