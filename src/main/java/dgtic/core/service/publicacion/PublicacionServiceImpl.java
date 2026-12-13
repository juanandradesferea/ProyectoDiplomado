package dgtic.core.service.publicacion;

import dgtic.core.exception.ExistException;
import dgtic.core.exception.NotFoundElementException;
import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.paciente.entity.PacienteEntity;
import dgtic.core.model.publicacion.dto.PublicacionRequestDto;
import dgtic.core.model.publicacion.dto.PublicacionResponseDto;
import dgtic.core.model.publicacion.entity.PublicacionEntity;
import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import dgtic.core.repository.especialidad.EspecialidadRepository;
import dgtic.core.repository.publicacion.PublicacionDatatableRepository;
import dgtic.core.repository.publicacion.PublicacionRepository;
import dgtic.core.repository.usuarioPortalAdministracion.AdministradorDatatableRepository;
import dgtic.core.repository.usuarioPortalAdministracion.UsuarioRepository;
import dgtic.core.util.ValidacionesFechas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;

@Service
public class PublicacionServiceImpl implements PublicacionService{
    @Autowired
    private MessageSource messageSource;

    private final PublicacionRepository repository;
    private PublicacionDatatableRepository datatableRepository;
    private final UsuarioRepository administradorRepository;
    private final EspecialidadRepository especialidadRepository;

    public PublicacionServiceImpl(PublicacionRepository repository, PublicacionDatatableRepository datatableRepository, UsuarioRepository administradorRepository, EspecialidadRepository especialidadRepository){
        this.repository = repository;
        this.datatableRepository = datatableRepository;
        this.administradorRepository = administradorRepository;
        this.especialidadRepository = especialidadRepository;
    }

    @Override
    public void validarCrearPublicacion(PublicacionRequestDto publicacionRequestDto) {
        repository.findByTituloAndBorradoFalse(publicacionRequestDto.getTitulo())
                .ifPresent(u -> {
                    throw new ExistException(
                            messageSource.getMessage("Publicacion.titulo.duplicado", null, Locale.getDefault())
                    );
                });

        UsuarioPortalAdministracionEntity autor  = administradorRepository.findByIdAndRolId(publicacionRequestDto.getAdministrador(),3).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Administrador.nombre.noEncontrado",
                        null, Locale.getDefault())));

        EspecialidadEntity especialidad = especialidadRepository.findById(publicacionRequestDto.getEspecialidad()).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                        null, Locale.getDefault())));

        PublicacionEntity publicacion = convertirPublicacionRequestDtoToEntity(publicacionRequestDto);
        publicacion.setEspecialidad(especialidad);
        publicacion.setAdministrador(autor);
        repository.save(publicacion);
    }

    @Override
    public void validarEditarPublicacion(PublicacionRequestDto publicacionRequestDto, int id) {
        PublicacionEntity publicacion = repository.findById(id).orElseThrow(
                ()->new NotFoundElementException(messageSource.getMessage("Publicacion.titulo.noEncontrado",
                        null, Locale.getDefault())
                ));

        repository.findByTituloAndBorradoFalseAndIdNot(publicacionRequestDto.getTitulo(), id)
                .ifPresent(u -> {
                    throw new ExistException(
                            messageSource.getMessage("Publicacion.titulo.duplicado", null, Locale.getDefault())
                    );
                });

        UsuarioPortalAdministracionEntity autor  = administradorRepository.findByIdAndRolId(publicacionRequestDto.getAdministrador(),3).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Administrador.nombre.noEncontrado",
                        null, Locale.getDefault())));

        EspecialidadEntity especialidad = especialidadRepository.findById(publicacionRequestDto.getEspecialidad()).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                        null, Locale.getDefault())));

        publicacion.setTitulo(publicacionRequestDto.getTitulo());
        publicacion.setContenido(publicacionRequestDto.getContenido());
        publicacion.setFechaActualizacion(LocalDateTime.now());
        publicacion.setEspecialidad(especialidad);
        publicacion.setAdministrador(autor);
        repository.save(publicacion);
    }

    @Override
    public boolean deshabilitar(int id) {
        PublicacionEntity publicacion = repository.findById(id).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Publicacion.titulo.noEncontrado",
                        null, Locale.getDefault())));

        publicacion.setHabilitado(!publicacion.getHabilitado());
        publicacion.setFechaActualizacion(LocalDateTime.now());
        repository.save(publicacion);
        return publicacion.getHabilitado();
    }

    @Override
    public Map<String, Object> datatable(String nombre, int limit, int offset) {
        return datatableRepository.datatablePublicaciones(nombre,limit,offset);
    }

    @Override
    public PublicacionResponseDto obtenerPorId(int id) {
        PublicacionEntity publicacion = repository.findById(id).orElseThrow(()-> {
            throw new NotFoundElementException(
                    messageSource.getMessage("Publicacion.titulo.noEncontrado", null, Locale.getDefault())
            );
        });
        return convertirEntityToPublicacionResponseDto(publicacion);
    }

    @Override
    public boolean eliminar(int id) {
        PublicacionEntity publicacion = repository.findById(id).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Publicacion.titulo.noEncontrado",
                        null, Locale.getDefault())));

        publicacion.setBorrado(true);
        publicacion.setFechaActualizacion(LocalDateTime.now());
        repository.save(publicacion);
        return true;
    }

    private PublicacionEntity convertirPublicacionRequestDtoToEntity(PublicacionRequestDto publicacionRequestDto){
        return PublicacionEntity.builder()
                .titulo(publicacionRequestDto.getTitulo())
                .contenido(publicacionRequestDto.getContenido())
                .habilitado(true)
                .borrado(false)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();
    }

    private PublicacionResponseDto convertirEntityToPublicacionResponseDto(PublicacionEntity publicacion){
        return PublicacionResponseDto.builder()
                .id(publicacion.getId())
                .titulo(publicacion.getTitulo())
                .contenido(publicacion.getContenido())
                .especialidad(publicacion.getEspecialidad().getNombre())
                .autor(publicacion.getAdministrador().getNombre() + " " + publicacion.getAdministrador().getApellidoPaterno())
                .fecha(ValidacionesFechas.formatearFechaHora(publicacion.getFechaCreacion()))
                .build();
    }
}
