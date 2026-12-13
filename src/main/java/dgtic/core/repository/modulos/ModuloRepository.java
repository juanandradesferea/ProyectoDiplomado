package dgtic.core.repository.modulos;

import dgtic.core.model.modulo.entity.ModuloEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModuloRepository extends JpaRepository<ModuloEntity,Long> {
    List<ModuloEntity> findByVisibleTrueOrderById();
}
