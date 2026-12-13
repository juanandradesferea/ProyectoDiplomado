package dgtic.core.service.modulo;

import dgtic.core.model.modulo.dto.ModuloDto;
import dgtic.core.model.modulo.entity.ModuloEntity;

import java.util.List;

public interface ModuloService {
    List<ModuloDto> obtenerModulos();
}
