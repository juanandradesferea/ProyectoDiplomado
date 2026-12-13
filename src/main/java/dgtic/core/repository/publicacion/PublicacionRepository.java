package dgtic.core.repository.publicacion;

import dgtic.core.model.paciente.entity.PacienteEntity;
import dgtic.core.model.publicacion.entity.PublicacionEntity;
import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PublicacionRepository  extends JpaRepository<PublicacionEntity,Integer> {
    Optional<PublicacionEntity> findById(int id);
    Optional<PublicacionEntity> findByTituloAndBorradoFalse(String titulo);
    Optional<PublicacionEntity> findByTituloAndBorradoFalseAndIdNot(String titulo, Integer id);
}
