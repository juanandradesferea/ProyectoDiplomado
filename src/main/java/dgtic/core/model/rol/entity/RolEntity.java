package dgtic.core.model.rol.entity;

import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "roles")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class RolEntity {

    @Id
    @Column(name = "idRol")
    private int id;

    @Column
    private String nombreRol;

    @OneToMany(mappedBy = "rol")
    private List<UsuarioPortalAdministracionEntity> usuarios;

    public RolEntity(){

    }

    public RolEntity(int id){
        this.id=id;
    }

    @Override
    public String toString() {
        return "Rol{" +
                "id=" + id +
                ", nombreRol='" + nombreRol + '\'' +
                '}';
    }
}
