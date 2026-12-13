package dgtic.core.model.especialidad.entity;

import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "especialidades")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class EspecialidadEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "idEspecialidad")
    private int id;

    @Column
      private String nombre;

    @Column
    private Boolean habilitado;

    @Column
    private Boolean borrado;


    @Column
    private LocalDateTime fechaCreacion;

    @Column
    private LocalDateTime fechaActualizacion;

    @OneToMany(mappedBy = "especialidad")
    private List<UsuarioPortalAdministracionEntity> usuarios;

    public EspecialidadEntity(){

    }

    public EspecialidadEntity(int id){
      this.id = id;
    }

    @Override
    public String toString() {
        return "Especialidad{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", habilitado=" + habilitado +
                ", borrado=" + borrado +
                ", fechaCreacion=" + fechaCreacion +
                ", fechaActualizacion=" + fechaActualizacion +
                '}';
    }
}
