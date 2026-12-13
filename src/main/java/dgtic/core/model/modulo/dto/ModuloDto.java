package dgtic.core.model.modulo.dto;

import lombok.*;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
@Builder
public class ModuloDto {
    private Integer id;
    private String nombre;
    private String ruta;
    private Boolean visible;
}
