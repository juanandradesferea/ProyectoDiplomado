package dgtic.core.model.paciente.dto;


import jakarta.validation.constraints.Email;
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
public class PacienteRequestDto {
    @NotBlank(message = "{Paciente.nombre.required}" )
    @Size(max = 30, message = "{Paciente.nombre.maximo}")
    private String nombre;

    @NotBlank(message ="{Paciente.apellidoPaterno.required}" )
    @Size(max = 30, message = "{Paciente.apellidoPaterno.maximo}")
    private String apellidoPaterno;

    @Size(max = 30, message = "{Paciente.apellidoMaterno.maximo}")
    private String apellidoMaterno;

    @Email(message = "{Paciente.correoElectronico.invalido}")
    @NotBlank(message = "{Paciente.correoElectronico.required}")
    @Size(max = 100, message = "{Paciente.correoElectronico.maximo}")
    private String correoElectronico;
    @NotBlank(message = "{Paciente.celular.required}")
    @Size(max = 15, message = "{Paciente.celular.maximo}")
    private String celular;
    @Size(max = 15, message = "{Paciente.fechaNacimiento.maximo}")
    private String fechaNacimiento;
    @NotNull(message = "{Paciente.genero.required}")
    private String genero;

}
