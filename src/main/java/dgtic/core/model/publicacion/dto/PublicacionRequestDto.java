package dgtic.core.model.publicacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PublicacionRequestDto {

    @NotBlank(message = "{Publicacion.titulo.required}" )
    @Size(max = 100, message = "{Publicacion.titulo.maximo}")
    private String titulo;

    @NotBlank(message ="{Publicacion.contenido.required}" )
    @Size(max = 1000, message = "{Publicacion.contenido.maximo}")
    private String contenido;

    @NotNull(message = "{Publicacion.administrador.required}")
    private Integer administrador;
    @NotNull(message = "{Publicacion.especialidad.required}")
    private Integer especialidad;

}
