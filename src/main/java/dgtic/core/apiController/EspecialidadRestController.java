package dgtic.core.apiController;


import dgtic.core.model.datatable.DatatableRequestDto;
import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.especialidad.dto.EspecialidadResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.service.especialidad.EspecialidadService;
import dgtic.core.service.rol.RolService;
import dgtic.core.util.ApiResponse;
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
@RequestMapping("api/portalweb/especialidades")
public class EspecialidadRestController {
    @Autowired
    private MessageSource messageSource;

    @Autowired
    private EspecialidadService especialidadService;

    @Autowired
    private RolService rolService;

    @GetMapping(value="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> datatable(@ModelAttribute("especialidad") DatatableRequestDto especialidad) {
        System.out.println(especialidad);
        Map<String, Object> data = especialidadService.datatableEspecialidades(null, especialidad.getStart(), especialidad.getLength());
        Map<String, Object> response = new HashMap<>();

        System.out.println(data.get("data"));
        response.put("draw", especialidad.getDraw());
        response.put("recordsTotal", data.get("totalData"));
        response.put("recordsFiltered", data.get("totalFiltered"));
        response.put("data", data.get("data"));
        System.out.println(response);

        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<EspecialidadDto>> get(@Positive @PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("ok", especialidadService.obtenerPorId(id)));
    }

    @PostMapping(value="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> insert(@Valid @ModelAttribute("especialidad") EspecialidadDto especialidad){
        especialidadService.validarCrearEspecialidad(especialidad);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("La especialidad se ha creado correctamente", null));
    }

    @PutMapping(value="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable int id, @Valid @ModelAttribute("especialidad") EspecialidadDto especialidad){
        especialidadService.validarEditarEspecialidad(especialidad,id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("La especialidad se ha editado correctamente", null));
    }

    @PatchMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> habilitar(@PathVariable int id ){
        boolean habilitado =  especialidadService.deshabilitar(id);
        String message = !habilitado ? "La especialidad se deshabilitó correctamente" : "La especialidad se habilitó correctamente";
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, null));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable int id ){
        boolean habilitado =  especialidadService.eliminar(id);
        String message = "La especialidad se eliminó correctamente" ;
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, null));
    }
}
