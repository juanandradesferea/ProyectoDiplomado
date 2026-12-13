package dgtic.core.repository.especialidad;

import dgtic.core.model.especialidad.dto.EspecialidadDatatableDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class EspecialidadDatatableRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public  Map<String,Object> datatableEspecialidad(String nombre, int offset, int limit){
        StringBuilder fromSql = new StringBuilder();
        fromSql.append("""
            FROM especialidades e
            WHERE borrado = 0
        """ );
        Map<String, Object> parametros = new HashMap<>();
        if(nombre != null){
            fromSql.append(" AND lower(nombre) like '%:nombre%' ");
            parametros.put("nombre", nombre);
        }

        String countSql = "Select count(*) from especialidades where borrado = 0";
        Query countTotalQuery = entityManager.createNativeQuery(countSql);

        int totalData =((Number) countTotalQuery.getSingleResult()).intValue();

        String countFilteredSql = "Select count(*) from especialidades " + fromSql.toString();
        Query countFilteredQuery = entityManager.createNativeQuery(countFilteredSql);
        parametros.forEach(countFilteredQuery::setParameter);

        int totalFilteredData =((Number) countTotalQuery.getSingleResult()).intValue();

        fromSql.append("""
            order by idEspecialidad desc
            limit :limit offset :offset 
        """ );
        parametros.put("limit", limit);
        parametros.put("offset", offset);

        String especialidadSql = """
           Select idEspecialidad,nombre,habilitado,borrado
        """  + fromSql.toString();

        Query dataQuery = entityManager.createNativeQuery(especialidadSql);
        parametros.forEach(dataQuery::setParameter);

        @SuppressWarnings("unchecked")
        List<Object[]> resultados = dataQuery.getResultList();
        List<EspecialidadDatatableDto> lista = resultados.stream()
                .map(fila -> new EspecialidadDatatableDto(
                        ((Number) fila[0]).intValue(),
                        (String) fila[1],
                        (Boolean) fila[2],
                        (Boolean) fila[3]
                ))
                .toList();

        Map<String,Object> respuesta = new HashMap<>();
        respuesta.put("totalData",  totalData);
        respuesta.put("totalFiltered", totalFilteredData);
        respuesta.put("data", lista);
        return respuesta;
    }
}
