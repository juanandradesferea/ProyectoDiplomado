package dgtic.core.model.publicacion.entity;

import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "publicaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicacionEntity {
    @Id
    @Column(name = "idPublicacion")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String titulo;
    @Column
    private String contenido;
    @Column
    private String imagen;
    @Column
    private Boolean habilitado;
    @Column
    private Boolean borrado;

    @ManyToOne
    @JoinColumn(name = "idEspecialidad")
    private EspecialidadEntity especialidad;

    @ManyToOne
    @JoinColumn(name = "idUsuarioPortalAdministracion")
    private UsuarioPortalAdministracionEntity administrador;

    @Column(name = "fechaCreacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;


}
