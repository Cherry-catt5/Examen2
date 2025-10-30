package pe.edu.upeu.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.upeu.emuns.Perfil;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "Usuario")
public class Usuario {
    @Id
    private String idUsuario;

    private String usuario;
    private String clave;

    @Enumerated(EnumType.STRING)
    private Perfil perfil;

}

