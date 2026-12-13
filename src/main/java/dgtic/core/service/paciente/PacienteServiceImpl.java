package dgtic.core.service.paciente;

import dgtic.core.exception.ExistException;
import dgtic.core.exception.NotFoundElementException;
import dgtic.core.exception.NotFoundPageException;
import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.paciente.dto.PacienteRequestDto;
import dgtic.core.model.paciente.dto.PacienteResponseDto;
import dgtic.core.model.paciente.entity.PacienteEntity;
import dgtic.core.model.rol.entity.RolEntity;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradoresRequestDto;
import dgtic.core.model.usuarioPortalAdministracion.entity.UsuarioPortalAdministracionEntity;
import dgtic.core.repository.paciente.PacienteDatatableRepository;
import dgtic.core.repository.paciente.PacienteRepository;
import dgtic.core.repository.usuarioPortalAdministracion.AdministradorDatatableRepository;
import dgtic.core.repository.usuarioPortalAdministracion.UsuarioRepository;
import dgtic.core.util.ValidacionesFechas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService{
    @Autowired
    private MessageSource messageSource;

    private final PacienteDatatableRepository datatableRepository;
    private final PacienteRepository repository;


    public PacienteServiceImpl(PacienteDatatableRepository datatableRepository, PacienteRepository repository){
        this.datatableRepository = datatableRepository;
        this.repository = repository;
    }

    @Override
    public Map<String, Object> datatable(String nombre, int limit, int offset) {
        return datatableRepository.datatablePacientes(nombre,limit,offset);

    }

    @Override
    public void validarCrearPaciente(PacienteRequestDto pacienteDto) {
        LocalDate fechaNacimiento = null;
        if(pacienteDto.getFechaNacimiento() != null){
             fechaNacimiento = ValidacionesFechas.validarYConvertirFecha(pacienteDto.getFechaNacimiento(), "fechaNacimiento");
        }
        PacienteEntity.Genero generoValido = PacienteEntity.Genero.fromString(pacienteDto.getGenero());
        repository.findByCorreoElectronicoAndBorradoFalse(pacienteDto.getCorreoElectronico()).ifPresent(p -> {
                    throw new ExistException(
                            messageSource.getMessage("Paciente.correoElectronico.duplicado", null, Locale.getDefault())
                    );
                });

        PacienteEntity paciente = convertirPacienteRequestDtotoEntity(pacienteDto);

        paciente.setGenero(generoValido);
        paciente.setFechaNacimiento(fechaNacimiento);
        repository.save(paciente);

    }

    @Override
    public void validarEditarPaciente(PacienteRequestDto pacienteDto, int id) {

        PacienteEntity paciente = repository.findById(id).orElseThrow(
                ()->new NotFoundElementException(messageSource.getMessage("Paciente.nombre.noEncontrado",
                        null, Locale.getDefault())
                ));

        repository.findByCorreoElectronicoAndBorradoFalseAndIdNot(pacienteDto.getCorreoElectronico(), id).ifPresent(p-> {
            throw new ExistException(
                    messageSource.getMessage("Paciente.correoElectronico.duplicado", null, Locale.getDefault())
            );
        });

        LocalDate fechaNacimiento = null;
        if(pacienteDto.getFechaNacimiento() != null){
            fechaNacimiento = ValidacionesFechas.validarYConvertirFecha(pacienteDto.getFechaNacimiento(), "fechaNacimiento");
        }
        PacienteEntity.Genero generoValido = PacienteEntity.Genero.fromString(pacienteDto.getGenero());
        paciente.setNombre(pacienteDto.getNombre());
        paciente.setApellidoPaterno(pacienteDto.getApellidoPaterno());
        paciente.setApellidoMaterno(pacienteDto.getApellidoMaterno());
        paciente.setCorreoElectronico(pacienteDto.getCorreoElectronico());
        paciente.setCelular(pacienteDto.getCelular());
        paciente.setGenero(generoValido);
        paciente.setFechaNacimiento(fechaNacimiento);
        paciente.setFechaActualizacion(LocalDateTime.now());
        repository.save(paciente);
    }



    @Override
    public boolean deshabilitar(int id) {
        PacienteEntity paciente = repository.findById(id).orElseThrow(()-> {
            throw new NotFoundPageException(
                    messageSource.getMessage("Paciente.nombre.noEncontrado", null, Locale.getDefault())
            );
        });

        paciente.setHabilitado(!paciente.getHabilitado());
        paciente.setFechaActualizacion(LocalDateTime.now());
        repository.save(paciente);
        return paciente.getHabilitado();
    }

    @Override
    public PacienteResponseDto obtenerPorId(int id) {
        PacienteEntity paciente = repository.findById(id).orElseThrow(()-> {
            throw new NotFoundElementException(
                    messageSource.getMessage("Paciente.nombre.noEncontrado", null, Locale.getDefault())
            );
        });
        return convertirPacienteEntitytoResponseDto(paciente);
    }

    @Override
    public boolean eliminar(int id) {
        PacienteEntity paciente = repository.findById(id).orElseThrow(()-> {
            throw new NotFoundPageException(
                    messageSource.getMessage("Paciente.nombre.noEncontrado", null, Locale.getDefault())
            );
        });
        paciente.setBorrado(!paciente.getBorrado());
        paciente.setFechaActualizacion(LocalDateTime.now());
        repository.save(paciente);
        return paciente.getHabilitado();
    }

    private PacienteEntity convertirPacienteRequestDtotoEntity(PacienteRequestDto pacienteDto){
        return PacienteEntity.builder()
                .nombre(pacienteDto.getNombre())
                .apellidoPaterno(pacienteDto.getApellidoPaterno())
                .apellidoMaterno(pacienteDto.getApellidoMaterno())
                .correoElectronico(pacienteDto.getCorreoElectronico())
                .celular(pacienteDto.getCelular())
                .borrado(false)
                .habilitado(true)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();
    }

    private PacienteResponseDto convertirPacienteEntitytoResponseDto(PacienteEntity paciente){
        return PacienteResponseDto.builder()
                .id(paciente.getId())
                .nombre(paciente.getNombre())
                .apellidoPaterno(paciente.getApellidoPaterno())
                .apellidoMaterno(paciente.getApellidoMaterno())
                .correoElectronico(paciente.getCorreoElectronico())
                .celular(paciente.getCelular())
                .fechaNacimiento(paciente.getFechaNacimiento() != null ? ValidacionesFechas.formatearFecha(paciente.getFechaNacimiento()) : null)
                .genero(paciente.getGenero() != null ? paciente.getGenero().name() : null)
                .build();
    }
}
