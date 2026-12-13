package dgtic.core.model.usuarioPortalAdministracion.entity;

import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.rol.entity.RolEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuariosportaladministracion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioPortalAdministracionEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "idUsuarioPortalAdministracion")
    private Integer id;

    @Column
    private String nombre;

    @Column(name = "apellidoPaterno")
    private String apellidoPaterno;

    @Column(name = "apellidoMaterno")
    private String apellidoMaterno;

    @Column(name = "correoElectronico",unique = true)
    private String correoElectronico;

    @Column
    private String contrasenia;

    @Column
    private Boolean habilitado;

    @Column
    private Boolean borrado;

    @ManyToOne
    @JoinColumn(name = "idRol")
    private RolEntity rol;

    @ManyToOne
    @JoinColumn(name = "idEspecialidad")
    private EspecialidadEntity especialidad;

    @Column(name = "fechaCreacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;

    //@OneToMany(mappedBy = "especialista")
    //private List<Cita> citasAtendidas;



    @Override
    public String toString() {
        return "UsuariosPortalAdministracion{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidoPaterno='" + apellidoPaterno + '\'' +
                ", apellidoMaterno='" + apellidoMaterno + '\'' +
                ", correoElectronico='" + correoElectronico + '\'' +
                ", contrasenia='" + contrasenia + '\'' +
                ", habilitado=" + habilitado +
                ", borrado=" + borrado +
                ", rol=" + rol +
                ", especialidad=" + especialidad +
                ", fechaCreacion=" + fechaCreacion +
                ", fechaActualizacion=" + fechaActualizacion +
                '}';
    }
}
