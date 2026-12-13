package dgtic.core.apiController;

import dgtic.core.model.datatable.DatatableRequestDto;
import dgtic.core.model.paciente.dto.PacienteResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;
import dgtic.core.service.administradores.AdministradorService;
import dgtic.core.service.especialidad.EspecialidadService;
import dgtic.core.service.rol.RolService;
import dgtic.core.util.ApiResponse;
import dgtic.core.validation.AdministradoresValidation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/portalweb/administradores")
public class AdministradoresRestController {
    @Autowired
    private MessageSource messageSource;

    @Autowired
    private EspecialidadService especialidadService;

    @Autowired
    private RolService rolService;

    @Autowired
    private AdministradorService administradorService;

    @Autowired
    private AdministradoresValidation administradoresValidation;

    @GetMapping(value="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> datatable(@ModelAttribute("datatable") DatatableRequestDto datatableRequestDto){
        Map<String, Object> data = administradorService.datatable(null,datatableRequestDto.getStart(), datatableRequestDto.getLength());
        Map<String, Object> response = new HashMap<>();

        System.out.println(data.get("data"));
        response.put("draw", datatableRequestDto.getDraw());
        response.put("recordsTotal", data.get("totalData"));
        response.put("recordsFiltered", data.get("totalFiltered"));
        response.put("data", data.get("data"));
        System.out.println(response);

        //especialidadService.existePorNombre(especialidad.getNombre());
        //especialidadService.guardar(especialidad);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @PostMapping("/")
    public ResponseEntity<ApiResponse<Void>> add(@Valid @ModelAttribute("administrador") AdministradoresRequestDto administrador){
        administradorService.validarCrearAdministrador(administrador);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("El administrador se ha creado correctamente", null));
    }


    @GetMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<AdministradorResponseDto>> get(@Positive @PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("ok", administradorService.obtenerPorId(id)));
    }

    @PutMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable int id, @Valid @ModelAttribute("administrador") AdministradoresRequestDto administrador){
        administradorService.validarEditarAdministrador(administrador,id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("El administrador se ha editado correctamente", null));
    }

    @PatchMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> habilitar(@PathVariable int id ){
        boolean habilitado =  administradorService.deshabilitar(id);
        String message = !habilitado ? "El administrador se deshabilitó correctamente" : "El administrador se habilitó correctamente";
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, null));
    }

    @DeleteMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable int id ){
        boolean habilitado =  administradorService.eliminar(id);
        String message = "El administrador se eliminó correctamente" ;
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, null));
    }
}
