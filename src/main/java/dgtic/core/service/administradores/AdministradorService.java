package dgtic.core.service.administradores;

import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.rol.dto.RolResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface AdministradorService {
    void validarCrearAdministrador(AdministradoresRequestDto administradorDto);
    void validarEditarAdministrador(AdministradoresRequestDto administradorDto,int id);
    boolean deshabilitar(int id);
    Map<String, Object> datatable(String nombre, int limit, int offset);
    AdministradorResponseDto obtenerPorId(int id);
    boolean eliminar(int id);

}
