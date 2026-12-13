package dgtic.core.model.paciente.dto;

import dgtic.core.model.paciente.entity.PacienteEntity;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

import java.time.LocalDate;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@ToString
@Builder
public class PacienteDto {

    @Autowired
    private MessageSource messageSource;

    @NotBlank(message = "{Paciente.nombre.required}")
    @Size(max = 50, message = "{Paciente.nombre.maximo}")
    private String nombre;

    @NotBlank(message = "{Paciente.apellidoPaterno.required}")
    @Size(max = 50, message = "{Paciente.apellidoPaterno.maximo}")
    private String apellidoPaterno;

    @Size(max = 50, message = "{Paciente.apellidoMaterno.maximo}")
    private String apellidoMaterno;

    @NotBlank(message = "{Paciente.correoElectronico.required}")
    @Email(message = "{Paciente.correoElectronico.invalido}")
    @Size(max = 150, message = "{Paciente.correoElectronico.maximo}")
    private String correoElectronico;

    @NotBlank(message = "{Paciente.celular.required}")
    @Size(max = 15, message = "{Paciente.celular.maximo}")
    private String celular;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "{Paciente.genero.required}")
    private PacienteEntity.Genero genero;

    @NotNull(message =  "{Paciente.fechaNacimiento.required}")
    private LocalDate fechaNacimiento;
}
