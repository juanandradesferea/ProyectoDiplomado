package dgtic.core.model.especialidad.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class EspecialidadDatatableDto {
    private int id;
    private String nombre;
    private Boolean habilitado;
    private Boolean eliminado;

}
