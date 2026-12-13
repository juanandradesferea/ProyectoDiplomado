package dgtic.core.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value = "spring")
public class PrincipalController {
    // /spring/clase<----end point
    @RequestMapping(value = "clase", method = RequestMethod.GET)
    public String clase(Model model){
        model.addAttribute("contenido","RequestMapping (Clase)");
        return "principal/principal";
    }

    // /spring/getmapping <--- end point
    @GetMapping("getmapping")
    public String mapeo(Model model){
        model.addAttribute("contenido","GetMapping");
        return "principal/principal";
    }

    // /spring/parametros-uno/34 <-- end point
    @GetMapping("parametros-uno/{edad}")
    public String parametroUno(@PathVariable("edad") int dato, Model model){
        String cadena="Tu edad es "+ dato;
        model.addAttribute("contenido",cadena);
        return "principal/principal";
    }

    @GetMapping("parametros-dos/{edad}/{nombre}")
    public String parametroDos(@PathVariable("edad") int dato,
                               @PathVariable("nombre") String nombre,
                               Model model){
        String cadena="Hola "+ nombre + " tu edad es "+dato;
        model.addAttribute("contenido",cadena);
        return "principal/principal";
    }

    // /spring/requestparam?dato=DGTIC-1
    @GetMapping("requestparam")
    public String getRequestParam(@RequestParam(value = "dato") String info,
                                  Model model){
        String cadena="Tu información es: "+info;
        model.addAttribute("contenido",cadena);
        return "principal/principal";
    }

    // /spring/requestparam-v?dato=DGTIC-1&diplomado=Spring con Java <--end point
    @GetMapping("requestparam-v")
    public String getRequestParamDos(@RequestParam(value = "dato") String info,
                                     @RequestParam(value = "diplomado") String infoDos,
                                     Model model){
        String cadena="Tu información es: "+info + " Diplomado "+ infoDos;
        model.addAttribute("contenido",cadena);
        return "principal/principal";
    }

}
