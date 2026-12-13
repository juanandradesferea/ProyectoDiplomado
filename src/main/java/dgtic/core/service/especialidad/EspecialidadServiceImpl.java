package dgtic.core.service.especialidad;

import dgtic.core.exception.ExistException;
import dgtic.core.exception.NotAllowedDeletedException;
import dgtic.core.exception.NotFoundElementException;
import dgtic.core.exception.NotFoundPageException;
import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.especialidad.dto.EspecialidadResponseDto;
import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.repository.especialidad.EspecialidadDatatableRepository;
import dgtic.core.repository.especialidad.EspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
public class EspecialidadServiceImpl implements EspecialidadService{
    @Autowired
    private MessageSource messageSource;

    private final EspecialidadRepository repository;
    private final EspecialidadDatatableRepository datatableRepository;

    public EspecialidadServiceImpl(EspecialidadRepository especialidadRepository, EspecialidadDatatableRepository datatableRepository) {
        this.repository = especialidadRepository;
        this.datatableRepository = datatableRepository;
    }

    @Override
    @Transactional
    public void validarCrearEspecialidad(EspecialidadDto especialidadDto){

        Optional<EspecialidadEntity> especialidadEntity = repository.buscarPorNombre(especialidadDto.getNombre().trim().toLowerCase());
        if (especialidadEntity.isPresent()) {
            throw new ExistException(messageSource.getMessage("Especialidad.nombre.duplicado",
                        null, Locale.getDefault()));
        }else{
            repository.save(convertirDTOtoEntity(especialidadDto));
        }
    }

    @Override
    @Transactional
    public void validarEditarEspecialidad(EspecialidadDto especialidadDto, int id){
        Optional<EspecialidadEntity> especialidadBD = repository.findById(id);
        if(especialidadBD.isEmpty()){
            throw new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                    null, Locale.getDefault()));
        }
        Optional<EspecialidadEntity> especialidadEntity = repository.buscarPorNombreEditar(especialidadDto.getNombre().trim().toLowerCase(), id);
        if (especialidadEntity.isPresent()) {
            throw new ExistException(messageSource.getMessage("Especialidad.nombre.duplicado",
                        null, Locale.getDefault()));
        }

        EspecialidadEntity esp = especialidadBD.get();
        esp.setNombre(especialidadDto.getNombre().trim());
        esp.setFechaActualizacion(LocalDateTime.now());
        repository.save(esp);

    }

    @Override
    public List<EspecialidadResponseDto> obtenerTodos() {
        return repository.findAll().stream().map(especialidadEntity -> {
            return EspecialidadResponseDto.builder()
                    .id(especialidadEntity.getId())
                    .nombre(especialidadEntity.getNombre())
                    .build();
        }).toList();
    }


    @Override
    @Transactional
    public void guardar(EspecialidadDto especialidadDto){
       repository.save(convertirDTOtoEntity(especialidadDto));
    }

    @Override
    public Map<String, Object> datatableEspecialidades(String nombre, int limit, int offset) {
        return datatableRepository.datatableEspecialidad(nombre,limit,offset);
    }

    @Override
    @Transactional
    public boolean deshabilitar(int id) {
        Optional<EspecialidadEntity> especialidad = repository.findById(id);
        if(especialidad.isEmpty()){
            throw new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                    null, Locale.getDefault()));
        }
        EspecialidadEntity esp = especialidad.get();
        esp.setHabilitado(!esp.getHabilitado());
        esp.setFechaActualizacion(LocalDateTime.now());
        repository.save(esp);
        return esp.getHabilitado();
    }

    @Override
    public boolean eliminar(int id) {
        Optional<EspecialidadEntity> especialidad = repository.findById(id);
        if(especialidad.isEmpty()){
            throw new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                    null, Locale.getDefault()));
        }

        Long total = repository.contarPorEspecialidad(id);
        if(total > 0){
            throw new NotAllowedDeletedException(messageSource.getMessage("Especialidad.notDeleted",
                    null, Locale.getDefault()));
        }
        EspecialidadEntity esp = especialidad.get();
        esp.setBorrado(true);
        repository.save(esp);
        return true;
    }

    public EspecialidadDto obtenerPorId(int id){
        Optional<EspecialidadEntity> especialidad = repository.findById(id);
        if(especialidad.isEmpty()){
            throw new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                    null, Locale.getDefault()));
        }else{
            EspecialidadEntity esp = especialidad.get();
            return convertirEntityToDto(esp);
        }

    }


    private EspecialidadEntity convertirDTOtoEntity(EspecialidadDto especialidadDto){
        EspecialidadEntity especialidad= EspecialidadEntity.builder()
                .nombre(especialidadDto.getNombre())
                .borrado(false)
                .habilitado(true)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();
        return especialidad;
    }

    private EspecialidadDto convertirEntityToDto(EspecialidadEntity especialidad){
        EspecialidadDto especialidadDto= EspecialidadDto.builder()
                .nombre(especialidad.getNombre())
                .build();
        return especialidadDto;
    }

    private EspecialidadResponseDto convertirEntityToDtoResponse(EspecialidadEntity especialidad){
        EspecialidadResponseDto especialidadDto= EspecialidadResponseDto.builder()
                .id(especialidad.getId())
                .nombre(especialidad.getNombre())
                .build();
        return especialidadDto;
    }
}
