package dgtic.core.repository.paciente;

import dgtic.core.model.paciente.entity.PacienteEntity;
import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository   extends JpaRepository<PacienteEntity,Integer> {
    Optional<PacienteEntity> findByCorreoElectronicoAndBorradoFalse(String correo);
    Optional<PacienteEntity> findByCorreoElectronicoAndBorradoFalseAndIdNot(String correo, Integer id);
    Optional<PacienteEntity> findById(int id);
}
