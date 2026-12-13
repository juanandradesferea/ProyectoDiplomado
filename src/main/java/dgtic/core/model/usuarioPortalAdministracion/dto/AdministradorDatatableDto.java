package dgtic.core.model.usuarioPortalAdministracion.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AdministradorDatatableDto {
    private int id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String correoElectronico;
    private Boolean habilitado;
    private Boolean borrado;
    private String rol;
    private String especialidad;
}
