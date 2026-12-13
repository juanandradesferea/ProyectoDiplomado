package dgtic.core.controller;

import dgtic.core.model.datatable.DatatableRequestDto;
import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;
import dgtic.core.service.administradores.AdministradorService;
import dgtic.core.service.especialidad.EspecialidadService;
import dgtic.core.service.rol.RolService;
import dgtic.core.service.usuario.UsuarioService;
import dgtic.core.util.ApiResponse;
import dgtic.core.validation.AdministradoresValidation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping(value = "administradores")
public class AdministradoresController extends BaseControler{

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

    @InitBinder("administrador")
    public void initBinder(WebDataBinder binder) {
        binder.addValidators(administradoresValidation);
    }

    @GetMapping("index")
    public String index(Model model){
        model.addAttribute("secction", "Administradores");
        return("administradores/index");
    }

    @GetMapping("agregarAdministrador")
    public String store( Model model){
        model.addAttribute("secction", "Administradores");
        model.addAttribute("especialidades", especialidadService.obtenerTodos());
        model.addAttribute("roles", rolService.obtenerTodos());
        if (!model.containsAttribute("administrador")) {
            model.addAttribute("administrador", new AdministradoresRequestDto());
        }

        return("administradores/agregarAdministrador");
    }


    @GetMapping("detalleAdministrador/{id}")
    public String detail(@PathVariable int id, Model model){
        model.addAttribute("secction", "Administradores");
        model.addAttribute("especialidades", especialidadService.obtenerTodos());
        model.addAttribute("roles", rolService.obtenerTodos());
        model.addAttribute("administradorDetail", administradorService.obtenerPorId(id));
        model.addAttribute("idAdmin", id);
        return("administradores/detalleAdministrador");
    }

    @GetMapping("editarAdministrador/{id}")
    public String edit(@PathVariable int id, Model model){
        model.addAttribute("secction", "Administradores");
        model.addAttribute("especialidades", especialidadService.obtenerTodos());
        model.addAttribute("roles", rolService.obtenerTodos());
        model.addAttribute("administradorDetail", administradorService.obtenerPorId(id));
        model.addAttribute("idAdmin", id);
        return("administradores/editarAdministrador");
    }

}
