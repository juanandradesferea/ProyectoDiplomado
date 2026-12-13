package dgtic.core.repository.usuarioPortalAdministracion;

import dgtic.core.model.especialidad.dto.EspecialidadDatatableDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorDatatableDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class AdministradorDatatableRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public  Map<String,Object> datatableAdministradores(String nombre, int offset, int limit){
        StringBuilder fromSql = new StringBuilder();
        fromSql.append("""
            FROM usuariosportaladministracion u
            inner join roles r on r.idRol = u.idRol
            left join especialidades e on e.idEspecialidad = u.idEspecialidad 
            WHERE u.borrado = 0
        """ );
        Map<String, Object> parametros = new HashMap<>();
        if(nombre != null){
            fromSql.append(" AND (lower(u.nombre) like '%:nombre%' OR lower(u.apellidoPaterno) like '%:nombre%'" +
                    " OR lower(u.apellidoMaterno) like '%:nombre%' OR lower(u.correoElectronico) like '%:nombre%') ");
            parametros.put("nombre", nombre);
        }

        String countSql = "Select count(*) from usuariosportaladministracion where borrado = 0";
        Query countTotalQuery = entityManager.createNativeQuery(countSql);

        int totalData =((Number) countTotalQuery.getSingleResult()).intValue();

        String countFilteredSql = "Select count(*)  " + fromSql.toString();
        Query countFilteredQuery = entityManager.createNativeQuery(countFilteredSql);
        parametros.forEach(countFilteredQuery::setParameter);

        int totalFilteredData =((Number) countTotalQuery.getSingleResult()).intValue();

        fromSql.append("""
            order by u.idUsuarioPortalAdministracion desc
            limit :limit offset :offset 
        """ );
        parametros.put("limit", limit);
        parametros.put("offset", offset);

        String especialidadSql = """
           Select u.idUsuarioPortalAdministracion,u.nombre,u.apellidoPaterno, u.apellidoMaterno, u.correoElectronico,
                  u.habilitado,u.borrado, r.nombreRol, e.nombre as nombreEspecialidad 
        """  + fromSql.toString();

        Query dataQuery = entityManager.createNativeQuery(especialidadSql);
        parametros.forEach(dataQuery::setParameter);

        @SuppressWarnings("unchecked")
        List<Object[]> resultados = dataQuery.getResultList();
        List<AdministradorDatatableDto> lista = resultados.stream()
                .map(fila -> new AdministradorDatatableDto(
                        ((Number) fila[0]).intValue(),
                        (String) fila[1],
                        (String) fila[2],
                        (String) fila[3],
                        (String) fila[4],
                        (Boolean) fila[5],
                        (Boolean) fila[6],
                        (String) fila[7],
                        (String) fila[8]
                ))
                .toList();

        Map<String,Object> respuesta = new HashMap<>();
        respuesta.put("totalData",  totalData);
        respuesta.put("totalFiltered", totalFilteredData);
        respuesta.put("data", lista);
        return respuesta;
    }
}
