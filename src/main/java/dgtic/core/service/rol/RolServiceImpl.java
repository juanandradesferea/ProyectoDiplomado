package dgtic.core.service.rol;

import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.rol.dto.RolDto;
import dgtic.core.model.rol.dto.RolResponseDto;
import dgtic.core.model.rol.entity.RolEntity;
import dgtic.core.repository.especialidad.EspecialidadRepository;
import dgtic.core.repository.rol.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {
    @Autowired
    private MessageSource messageSource;

    private final RolRepository repository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.repository = rolRepository;
    }

    @Override
    public Optional<RolDto> buscarPorNombre(String nombre) throws Exception {

        Optional<RolEntity> rolEntity = repository.findFirstByNombreRol(nombre);
        if (rolEntity.isPresent()) {
           throw new Exception(messageSource.getMessage("Rol.nombre.duplicado",
                   null, Locale.getDefault()));
        }
        return Optional.empty();
    }

    @Override
    public void guardar(RolDto rolDto) throws Exception {
        try {
            repository.save(convertirDTOtoEntity(rolDto));
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public List<RolResponseDto> obtenerTodos() {
        return repository.findAll().stream().map(rolEntity -> RolResponseDto.builder()
                .id(rolEntity.getId())
                .nombre(rolEntity.getNombreRol())
                .build()).toList();
    }

    private RolEntity convertirDTOtoEntity(RolDto rolDto){
        RolEntity rol= RolEntity.builder()
                .nombreRol(rolDto.getNombre())
                .build();
        return rol;
    }
}
