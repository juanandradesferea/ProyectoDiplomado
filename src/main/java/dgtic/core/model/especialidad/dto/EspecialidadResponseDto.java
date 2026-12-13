package dgtic.core.model.especialidad.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
@Builder
public class EspecialidadResponseDto {
    @Autowired
    private MessageSource messageSource;

    private Integer id;
    @NotBlank
    @Size(max = 30, message = "{Especialidad.nombre.maximo}")
    private String nombre;
}
