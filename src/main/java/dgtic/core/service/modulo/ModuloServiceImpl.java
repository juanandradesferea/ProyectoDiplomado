package dgtic.core.service.modulo;

import dgtic.core.model.modulo.dto.ModuloDto;
import dgtic.core.model.modulo.entity.ModuloEntity;
import dgtic.core.repository.modulos.ModuloRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ModuloServiceImpl implements ModuloService{

    private final ModuloRepository repository;

    public ModuloServiceImpl(ModuloRepository repository) {
        this.repository = repository;
    }
    @Override
    public List<ModuloDto> obtenerModulos() {
        List<ModuloEntity> modulos = repository.findByVisibleTrueOrderById();
        List<ModuloDto> modulosDto = new ArrayList<>();
        modulos.forEach(m -> {
            modulosDto.add(convertirEntityToDto(m));
        });
        return modulosDto;
    }

    private ModuloDto convertirEntityToDto(ModuloEntity moduloEntity){
        return ModuloDto.builder()
                .id(moduloEntity.getId())
                .nombre(moduloEntity.getNombre())
                .ruta(moduloEntity.getRuta())
                .visible(moduloEntity.getVisible())
                .build();
    }
}
