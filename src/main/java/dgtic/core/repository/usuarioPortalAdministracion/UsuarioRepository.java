package dgtic.core.repository.usuarioPortalAdministracion;

import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioPortalAdministracionEntity,Integer> {
    Optional<UsuarioPortalAdministracionEntity> findByCorreoElectronicoAndBorradoFalse(String correo);
    Optional<UsuarioPortalAdministracionEntity> findByCorreoElectronicoAndBorradoFalseAndIdNot(String correo, Integer id);
    Optional<UsuarioPortalAdministracionEntity> findById(int id);
    Optional<UsuarioPortalAdministracionEntity> findByIdAndRolId(int idAdministrador,int idRol);

}
