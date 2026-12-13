package dgtic.core.validation;

import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class AdministradoresValidation implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return AdministradoresRequestDto.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        AdministradoresRequestDto administardorDto = (AdministradoresRequestDto) target;
        //si el rol es especialista, validamos que venga la especialidad
        if (Integer.valueOf(2).equals(administardorDto.getRol())) {
            if (administardorDto.getEspecialidad() == null)  {
                errors.rejectValue("especialidad", "Administrador.especialidad.required");
            }
        }
    }
}
