package dgtic.core.service.rol;

import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.rol.dto.RolDto;
import dgtic.core.model.rol.dto.RolResponseDto;

import java.util.List;
import java.util.Optional;

public interface RolService {
    Optional<RolDto> buscarPorNombre(String nombre) throws Exception;
    void guardar(RolDto rolDto) throws Exception;
    List<RolResponseDto> obtenerTodos();

}
