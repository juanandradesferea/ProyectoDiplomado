package dgtic.core.repository.rol;

import dgtic.core.model.rol.entity.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RolRepository extends JpaRepository<RolEntity,Long> {
    Optional<RolEntity> findFirstByNombreRol(String nombre);
    List<RolEntity> findAll();

}