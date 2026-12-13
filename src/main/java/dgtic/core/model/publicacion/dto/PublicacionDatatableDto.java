package dgtic.core.model.publicacion.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PublicacionDatatableDto {
    private Integer id;
    private String titulo;
    private String autor;
    private String nombreEspecialidad;
    private Boolean habilitado;
    private Boolean borrado;
    private String fechaCreacion;
}
