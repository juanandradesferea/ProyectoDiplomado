package dgtic.core.controller;

//import dgtic.core.model.paciente.dto.UsuarioDto;
import dgtic.core.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(value = "formulario")
public class FormularioController {

    //@Autowired
    //UsuarioService usuarioService;
    // /formulario/ver-formulario <--end point
    //Desplegar el formulario
    @GetMapping("ver-formulario")
    public String verFormulario(Model model){
        model.addAttribute("contenido","Ingresa información");
        return("formulario/requestparam-post");
    }
    @PostMapping("recibir-informacion")
    public String recibirDatos(@RequestParam(value = "nombre") String nombre,
                               @RequestParam(value="edad",required = false) Integer edad,
                               Model model){
        /*String cadena="Sin formación";
        UsuarioDto usuarioDto= null;
        if(!nombre.isEmpty() && edad!=null){
            usuarioDto=UsuarioDto.builder()
                    .nombre(nombre)
                    .edad(edad)
                    .build();
            usuarioService.guardar(usuarioDto);
            //cadena="Tu nombre es: "+ nombre + " y tu edad es "+edad;
            cadena=usuarioDto.toString();
        }
        model.addAttribute("contenido",cadena);*/
        return "formulario/requestparam-post";
    }

}