package dgtic.core.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class InicioController {
    @Value("${mensaje.application}")
    private String valor;
    @RequestMapping(value = "/",method = RequestMethod.GET)
    public String inicio(Model modelo){
        modelo.addAttribute("mensaje" , "Diplomado de Spring");
        modelo.addAttribute("dato" , valor);
        return "inicio";
    }

    @RequestMapping(value = "salto", method = RequestMethod.GET)
    public String principal(Model model){
        model.addAttribute("contenido","Estas en la Principal");
        model.addAttribute("success","Revisa el formulario");
        return "principal/principal";
    }


}
