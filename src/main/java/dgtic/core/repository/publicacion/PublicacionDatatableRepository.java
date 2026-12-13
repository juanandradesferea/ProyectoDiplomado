package dgtic.core.repository.publicacion;

import dgtic.core.model.publicacion.dto.PublicacionDatatableDto;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorDatatableDto;
import dgtic.core.util.ValidacionesFechas;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PublicacionDatatableRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public Map<String,Object> datatablePublicaciones(String titulo, int offset, int limit){
        StringBuilder fromSql = new StringBuilder();
        fromSql.append("""
            FROM publicaciones p
            inner join usuariosPortalAdministracion u  on  u.idUsuarioPortalAdministracion = p.idUsuarioPortalAdministracion
            inner join especialidades e on e.idEspecialidad = p.idEspecialidad 
            WHERE p.borrado = 0
        """ );
        Map<String, Object> parametros = new HashMap<>();
        if(titulo != null){
            fromSql.append(" AND (lower(p.titulo) like '%:titulo%' ");
            parametros.put("titulo", titulo);
        }

        String countSql = "Select count(*) from publicaciones where borrado = 0";
        Query countTotalQuery = entityManager.createNativeQuery(countSql);

        int totalData =((Number) countTotalQuery.getSingleResult()).intValue();

        String countFilteredSql = "Select count(*)  " + fromSql.toString();
        Query countFilteredQuery = entityManager.createNativeQuery(countFilteredSql);
        parametros.forEach(countFilteredQuery::setParameter);

        int totalFilteredData =((Number) countTotalQuery.getSingleResult()).intValue();

        fromSql.append("""
            order by p.idPublicacion desc
            limit :limit offset :offset 
        """ );
        parametros.put("limit", limit);
        parametros.put("offset", offset);

        String especialidadSql = """
           Select p.idPublicacion, p.titulo,concat_ws(' ', u.nombre,u.apellidoPaterno) as autor, p.habilitado,p.borrado, 
                  e.nombre as nombreEspecialidad, p.fechaActualizacion 
        """  + fromSql.toString();

        Query dataQuery = entityManager.createNativeQuery(especialidadSql);
        parametros.forEach(dataQuery::setParameter);

        @SuppressWarnings("unchecked")
        List<Object[]> resultados = dataQuery.getResultList();
        List<PublicacionDatatableDto> lista = resultados.stream()
                .map(fila -> new PublicacionDatatableDto(
                        ((Number) fila[0]).intValue(),
                        (String) fila[1],
                        (String) fila[2],
                        (String) fila[5],
                        (Boolean) fila[3],
                        (Boolean) fila[4],
                        (String) ValidacionesFechas.formatearFechaHora((LocalDateTime) fila[6])
                ))
                .toList();

        Map<String,Object> respuesta = new HashMap<>();
        respuesta.put("totalData",  totalData);
        respuesta.put("totalFiltered", totalFilteredData);
        respuesta.put("data", lista);
        return respuesta;
    }
}
