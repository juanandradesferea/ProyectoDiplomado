package dgtic.core.service.administradores;

import dgtic.core.exception.ExistException;
import dgtic.core.exception.NotFoundElementException;
import dgtic.core.exception.NotFoundPageException;
import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.rol.entity.RolEntity;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorResponseDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;
import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import dgtic.core.repository.especialidad.EspecialidadDatatableRepository;
import dgtic.core.repository.especialidad.EspecialidadRepository;
import dgtic.core.repository.rol.RolRepository;
import dgtic.core.repository.usuarioPortalAdministracion.AdministradorDatatableRepository;
import dgtic.core.repository.usuarioPortalAdministracion.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
public class AdministradorServiceImpl implements AdministradorService{

    @Autowired
    private MessageSource messageSource;

    private final UsuarioRepository repository;
    private final AdministradorDatatableRepository datatableRepository;
    private final EspecialidadRepository especialidadRepository;
    private final RolRepository rolRepository;



    public AdministradorServiceImpl(UsuarioRepository repository, AdministradorDatatableRepository datatableRepository, EspecialidadRepository especialidadRepository, RolRepository rolRepository){
        this.repository = repository;
        this.datatableRepository = datatableRepository;
        this.especialidadRepository = especialidadRepository;
        this.rolRepository = rolRepository;
    }

    @Override
    public void validarCrearAdministrador(AdministradoresRequestDto administradorDto) {
        Optional<UsuarioPortalAdministracionEntity> admin = repository.findByCorreoElectronicoAndBorradoFalse(administradorDto.getCorreoElectronico());
        if(admin.isPresent()){
            throw new ExistException(messageSource.getMessage("Administrador.correo.duplicado",
                    null, Locale.getDefault()));
        }

        if(administradorDto.getEspecialidad() != null) {
            especialidadRepository.findById(administradorDto.getEspecialidad()).orElseThrow(
                    () -> new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                            null, Locale.getDefault()))
            );
        }


        rolRepository.findById(administradorDto.getRol().longValue()).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Rol.nombre.noEncontrado",
                        null, Locale.getDefault()))
        );
        repository.save(convertirAdministradoresRequestDtotoEntity(administradorDto));
    }

    @Override
    public void validarEditarAdministrador(AdministradoresRequestDto administradorDto, int id) {
        UsuarioPortalAdministracionEntity admin = repository.findById(id).orElseThrow(
                ()->new NotFoundElementException(messageSource.getMessage("Administrador.nombre.noEncontrado",
                null, Locale.getDefault())
         ));

        repository.findByCorreoElectronicoAndBorradoFalseAndIdNot(administradorDto.getCorreoElectronico(), id)
                .ifPresent(u -> {
                    throw new ExistException(
                            messageSource.getMessage("Administrador.correo.duplicado", null, Locale.getDefault())
                    );
                });

        if(administradorDto.getEspecialidad() != null) {
            especialidadRepository.findById(administradorDto.getEspecialidad()).orElseThrow(
                    () -> new NotFoundElementException(messageSource.getMessage("Especialidad.nombre.noEncontrado",
                            null, Locale.getDefault()))
            );
        }

        rolRepository.findById(administradorDto.getRol().longValue()).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Rol.nombre.noEncontrado",
                        null, Locale.getDefault()))
        );
        admin.setNombre(administradorDto.getNombre());
        admin.setApellidoPaterno(administradorDto.getApellidoPaterno());
        admin.setApellidoMaterno(administradorDto.getApellidoMaterno());
        admin.setCorreoElectronico(administradorDto.getCorreoElectronico());
        admin.setFechaActualizacion(LocalDateTime.now());
        repository.save(admin);
    }

    @Override
    public Map<String, Object> datatable(String nombre, int limit, int offset) {
        return datatableRepository.datatableAdministradores(nombre,limit,offset);
    }

    @Override
    public AdministradorResponseDto obtenerPorId(int id) {
        Optional<UsuarioPortalAdministracionEntity> administrador = repository.findById(id);
        if(administrador.isEmpty()){
            throw new NotFoundElementException(messageSource.getMessage("Administrador.nombre.noEncontrado",
                    null, Locale.getDefault()));
        }else{
            return convertirEntityToAdministradorResponseDto(administrador.get());
        }
    }

    @Override
    public boolean eliminar(int id) {
        UsuarioPortalAdministracionEntity admin = repository.findById(id).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Administrador.nombre.noEncontrado",
                        null, Locale.getDefault())));

        admin.setBorrado(!admin.getBorrado());
        admin.setFechaActualizacion(LocalDateTime.now());
        repository.save(admin);
        return admin.getHabilitado();
    }

    @Override
    @Transactional
    public boolean deshabilitar(int id) {
        UsuarioPortalAdministracionEntity admin = repository.findById(id).orElseThrow(
                ()-> new NotFoundElementException(messageSource.getMessage("Administrador.nombre.noEncontrado",
                        null, Locale.getDefault())));

        admin.setHabilitado(!admin.getHabilitado());
        admin.setFechaActualizacion(LocalDateTime.now());
        repository.save(admin);
        return admin.getHabilitado();
    }


    private UsuarioPortalAdministracionEntity convertirAdministradoresRequestDtotoEntity(AdministradoresRequestDto adminDto){
        UsuarioPortalAdministracionEntity admin= UsuarioPortalAdministracionEntity.builder()
                .nombre(adminDto.getNombre())
                .apellidoPaterno(adminDto.getApellidoPaterno())
                .apellidoMaterno(adminDto.getApellidoMaterno())
                .correoElectronico(adminDto.getCorreoElectronico())
                .rol(new RolEntity(adminDto.getRol()))
                .especialidad(adminDto.getEspecialidad() != null ? new EspecialidadEntity(adminDto.getEspecialidad()) : null)
                .borrado(false)
                .habilitado(true)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();
        return admin;
    }

    private AdministradorResponseDto convertirEntityToAdministradorResponseDto(UsuarioPortalAdministracionEntity admin){
        return AdministradorResponseDto.builder()
                .id(admin.getId())
                .nombre(admin.getNombre())
                .apellidoPaterno(admin.getApellidoPaterno())
                .apellidoMaterno(admin.getApellidoMaterno())
                .correoElectronico(admin.getCorreoElectronico())
                .idRol(admin.getRol().getId())
                .idEspecialidad(admin.getEspecialidad() != null ? admin.getEspecialidad().getId() : null)
                .build();
    }
}
