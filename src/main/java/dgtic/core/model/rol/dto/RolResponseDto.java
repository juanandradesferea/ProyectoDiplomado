package dgtic.core.model.rol.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
@Builder
public class RolResponseDto {
    private Integer id;
    private String nombre;
}
