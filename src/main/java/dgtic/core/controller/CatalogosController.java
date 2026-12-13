package dgtic.core.controller;

import dgtic.core.model.datatable.DatatableRequestDto;
import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.rol.dto.RolDto;
import dgtic.core.service.especialidad.EspecialidadService;
import dgtic.core.service.rol.RolService;
import dgtic.core.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping(value = "catalogos")
public class CatalogosController extends BaseControler{

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private EspecialidadService especialidadService;

    @Autowired
    private RolService rolService;


    @GetMapping("index")
    public String index(Model model){
        model.addAttribute("secction", "Catalogos");
        //model.addAttribute("especialidades", especialidadService.todasEspecialidades());
        model.addAttribute("roles", rolService.obtenerTodos());
        return("catalogos/index");
    }

    @GetMapping("agregarRol")
    public String storeRol(Model model){
        model.addAttribute("secction", "Catalogos");
        if (!model.containsAttribute("rol")) {
            model.addAttribute("rol", new RolDto());
        }
        return("catalogos/agregarRol");
    }

    @PostMapping("agregarRol")
    public String insertRol(@Valid @ModelAttribute("rol") RolDto rol){


        return "redirect:/catalogos/index";

    }

    @GetMapping("agregarEspecialidad")
    public String store( Model model){
        model.addAttribute("secction", "Catalogos");
        if (!model.containsAttribute("especialidad")) {
            model.addAttribute("especialidad", new EspecialidadDto());
        }
        return("catalogos/agregarEspecialidad");
    }

    @GetMapping("detalleEspecialidad/{id}")
    public String detail(@PathVariable int id, Model model){
        model.addAttribute("secction", "Catalogos");

        EspecialidadDto especialidad = especialidadService.obtenerPorId(id);
        model.addAttribute("especialidad", especialidad);
        model.addAttribute("idEspecialidad" , id);
        return("catalogos/detalleEspecialidad");
    }

    @PostMapping("editarEspecialidad/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable int id, @Valid @ModelAttribute("especialidad") EspecialidadDto especialidad){
        especialidadService.validarEditarEspecialidad(especialidad,id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("La especialidad se ha editado correctamente", null));
    }

    @PostMapping("agregarEspecialidad")
    public ResponseEntity<ApiResponse<Void>> insert(@Valid @ModelAttribute("especialidad") EspecialidadDto especialidad){
         especialidadService.validarCrearEspecialidad(especialidad);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("La especialidad se ha creado correctamente", null));
    }

    @PostMapping("datatableEspecialidades")
    public ResponseEntity<Map<String, Object>> datatable( @ModelAttribute("especialidad") DatatableRequestDto especialidad){
        System.out.println(especialidad);
        Map<String, Object> data = especialidadService.datatableEspecialidades(null,especialidad.getStart(), especialidad.getLength());
        Map<String, Object> response = new HashMap<>();

        System.out.println(data.get("data"));
        response.put("draw", especialidad.getDraw());
        response.put("recordsTotal", data.get("totalData"));
        response.put("recordsFiltered", data.get("totalFiltered"));
        response.put("data", data.get("data"));
        System.out.println(response);

        //especialidadService.existePorNombre(especialidad.getNombre());
        //especialidadService.guardar(especialidad);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping("habilitar/{id}")
    public ResponseEntity<ApiResponse<Void>> habilitar(@PathVariable int id ){
        boolean habilitado =  especialidadService.deshabilitar(id);
        String message = !habilitado ? "La especialidad se deshabilitó correctamente" : "La especialidad se habilitó correctamente";
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, null));
    }

    @PostMapping("eliminar/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable int id ){
        boolean habilitado =  especialidadService.eliminar(id);
        String message = "La especialidad se eliminó correctamente" ;
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(message, null));
    }
}
