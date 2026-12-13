package dgtic.core.service.especialidad;

import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.especialidad.dto.EspecialidadResponseDto;

import java.util.List;
import java.util.Map;

public interface EspecialidadService {
    void validarCrearEspecialidad(EspecialidadDto especialidadDto);
    void validarEditarEspecialidad(EspecialidadDto especialidadDto, int id);
    List<EspecialidadResponseDto> obtenerTodos();
    void guardar(EspecialidadDto especialidadDto);
    EspecialidadDto obtenerPorId(int id);
    Map<String, Object> datatableEspecialidades(String nombre, int limit, int offset);
    boolean deshabilitar(int id);
    boolean eliminar(int id);
}
