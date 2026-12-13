package dgtic.core.model.usuarioPortalAdministracion.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.*;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
@Builder
public class AdministradorResponseDto {

    private Integer id;

    private String nombre;

    private String apellidoPaterno;

    private String apellidoMaterno;

    private String correoElectronico;

    private Integer idRol;

    private Integer idEspecialidad;

}
