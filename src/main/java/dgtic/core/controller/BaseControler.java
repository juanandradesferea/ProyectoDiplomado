package dgtic.core.controller;

import dgtic.core.model.modulo.dto.ModuloDto;
import dgtic.core.service.modulo.ModuloService;
import dgtic.core.service.usuario.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
public class BaseControler {
    @Autowired
    ModuloService moduloService;

    @ModelAttribute("modulosPortal")
    public List<ModuloDto> obtenerPlantillaBase(){
        return moduloService.obtenerModulos();
    }
}
