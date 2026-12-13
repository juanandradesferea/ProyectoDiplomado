package dgtic.core.model.modulo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "modulos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ModuloEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "idModulo")
    private int id;

    @Column
    private String nombre;

    @Column
    private String ruta;

    @Column
    private Boolean visible;

}
