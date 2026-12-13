package dgtic.core.model.usuarioPortalAdministracion.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
@Builder
public class AdministradoresRequestDto {
    @NotBlank(message = "{Administrador.nombre.required}" )
    @Size(max = 30, message = "{Administrador.nombre.maximo}")
    private String nombre;
    @NotBlank(message ="{Administrador.apellidoPaterno.required}" )
    @Size(max = 30, message = "{Administrador.apellidoPaterno.maximo}")
    private String apellidoPaterno;
    @NotBlank
    @Size(max = 30, message = "{Administrador.apellidoMaterno.maximo}")
    private String apellidoMaterno;
    @Email(message = "{Administrador.correo.invalido}")
    @NotBlank(message = "{Administrador.correo.required}")
    @Size(max = 100, message = "{Administrador.correo.maximo}")
    private String correoElectronico;
    @NotNull(message = "{Administrador.rol.required}")
    @Max(value = 3, message ="{Administrador.rol.invalido}" )
    @Min(value = 1, message ="{Administrador.rol.invalido}" )
    private Integer rol;
    private Integer especialidad;

}
