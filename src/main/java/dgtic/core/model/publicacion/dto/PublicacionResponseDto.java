package dgtic.core.model.publicacion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PublicacionResponseDto {
    private Integer id;
    private String titulo;
    private String contenido;
    private String autor;
    private String especialidad;
    private String fecha;
}
