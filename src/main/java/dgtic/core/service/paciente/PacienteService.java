package dgtic.core.service.paciente;

import dgtic.core.model.paciente.dto.PacienteRequestDto;
import dgtic.core.model.paciente.dto.PacienteResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;

import java.util.Map;

public interface PacienteService {
    Map<String, Object> datatable(String nombre, int limit, int offset);
    void validarCrearPaciente(PacienteRequestDto pacienteDto);
    void validarEditarPaciente(PacienteRequestDto pacienteDto, int id);
    boolean deshabilitar(int id);
    PacienteResponseDto obtenerPorId(int id);
    boolean eliminar(int id);

}
