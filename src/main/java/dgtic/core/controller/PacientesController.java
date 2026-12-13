package dgtic.core.controller;

import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.service.especialidad.EspecialidadService;
import dgtic.core.service.usuario.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping(value = "pacientes")
public class PacientesController extends BaseControler{

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private EspecialidadService especialidadService;
    @GetMapping("index")
    public String index(Model model){
        model.addAttribute("secction", "Pacientes");
        return("pacientes/index");
    }


}
