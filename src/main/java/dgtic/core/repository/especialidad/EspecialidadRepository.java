package dgtic.core.repository.especialidad;

import dgtic.core.model.especialidad.dto.EspecialidadDatatableDto;
import dgtic.core.model.especialidad.dto.EspecialidadDto;
import dgtic.core.model.especialidad.entity.EspecialidadEntity;
import dgtic.core.model.modulo.entity.ModuloEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EspecialidadRepository extends JpaRepository<EspecialidadEntity,Long> {
    Optional<EspecialidadEntity> findFirstByNombre(String nombre);
    Optional<EspecialidadEntity> findById(int id);
    @Query(value = """
		    Select * from especialidades where lower(nombre) = :nombre and borrado=0 limit 1
		"""
            ,nativeQuery = true
    )
    Optional<EspecialidadEntity> buscarPorNombre(@Param("nombre") String nombre);
    List<EspecialidadEntity> findAll();

    @Query(value = """
		    Select * from especialidades where lower(nombre) = :nombre and idEspecialidad <> :id and borrado = 0 limit 1 
		"""
            ,nativeQuery = true
    )
    Optional<EspecialidadEntity> buscarPorNombreEditar(@Param("nombre") String nombre,@Param("id") int id);
    @Query(value = """
        SELECT count(*) from usuariosportaladministracion where idEspecialidad = :idEspecialidad and borrado = 0
    """, nativeQuery = true)
    Long contarPorEspecialidad(@Param("idEspecialidad") Integer idEspecialidad);

}