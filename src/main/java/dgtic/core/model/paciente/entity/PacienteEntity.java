package dgtic.core.model.paciente.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "pacientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPaciente")
    private Integer id;

    @Column
    private String nombre;

    @Column
    private String apellidoPaterno;

    @Column
    private String apellidoMaterno;

    @Column
    private String correoElectronico;

    @Column
    private String contrasenia;

    @Column
    private String celular;

    @Column
    @Enumerated(EnumType.STRING)
    private Genero genero;

    @Column
    private LocalDate fechaNacimiento;

    @Column
    private Boolean habilitado;

    @Column
    private Boolean borrado;

    @Column
    private LocalDateTime fechaCreacion;

    @Column
    private LocalDateTime fechaActualizacion;

    /*@OneToMany(mappedBy = "paciente", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Cita> citas;*/

    public enum Genero {
        Masculino, Femenino, Otro;

        public static Genero fromString(String valor) {
            if (valor == null || valor.isBlank()) {
                throw new IllegalArgumentException("El género es obligatorio");
            }

            for (Genero g : Genero.values()) {
                // equalsIgnoreCase permite que acepte "Masculino", "masculino" o "MASCULINO"
                if (g.name().equalsIgnoreCase(valor.trim())) {
                    return g;
                }
            }

            throw new IllegalArgumentException("Género no válido: '" + valor + "'. Valores permitidos: Masculino, Femenino, Otro");
        }
    }
}