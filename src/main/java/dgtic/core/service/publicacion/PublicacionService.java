package dgtic.core.service.publicacion;

import dgtic.core.model.publicacion.dto.PublicacionRequestDto;
import dgtic.core.model.publicacion.dto.PublicacionResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;

import java.util.Map;

public interface PublicacionService {
    void validarCrearPublicacion(PublicacionRequestDto administradorDto);
    void validarEditarPublicacion(PublicacionRequestDto administradorDto,int id);
    boolean deshabilitar(int id);
    Map<String, Object> datatable(String nombre, int limit, int offset);
    PublicacionResponseDto obtenerPorId(int id);
    boolean eliminar(int id);
}
