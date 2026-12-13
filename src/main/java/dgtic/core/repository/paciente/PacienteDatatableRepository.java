package dgtic.core.repository.paciente;

import dgtic.core.model.paciente.dto.PacienteDatatableDto;
import dgtic.core.model.paciente.entity.PacienteEntity;
import dgtic.core.model.usuarioPortalAdministracion.dto.AdministradorDatatableDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Repository
public class PacienteDatatableRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public  Map<String,Object> datatablePacientes(String nombre, int offset, int limit){
        StringBuilder fromSql = new StringBuilder();
        fromSql.append("""
            FROM pacientes p
            WHERE p.borrado = 0
        """ );
        Map<String, Object> parametros = new HashMap<>();
        if(nombre != null){
            fromSql.append(" AND (lower(p.nombre) like '%:nombre%' OR lower(p.apellidoPaterno) like '%:nombre%'" +
                    " OR lower(p.apellidoMaterno) like '%:nombre%' OR lower(p.correoElectronico) like '%:nombre%') ");
            parametros.put("nombre", nombre);
        }

        String countSql = "Select count(*) from pacientes where borrado = 0";
        Query countTotalQuery = entityManager.createNativeQuery(countSql);

        int totalData =((Number) countTotalQuery.getSingleResult()).intValue();

        String countFilteredSql = "Select count(*)  " + fromSql.toString();
        Query countFilteredQuery = entityManager.createNativeQuery(countFilteredSql);
        parametros.forEach(countFilteredQuery::setParameter);

        int totalFilteredData =((Number) countTotalQuery.getSingleResult()).intValue();

        fromSql.append("""
            order by p.idPaciente desc
            limit :limit offset :offset 
        """ );
        parametros.put("limit", limit);
        parametros.put("offset", offset);

        String especialidadSql = """
           Select p.idPaciente,p.nombre,p.apellidoPaterno, p.apellidoMaterno, p.correoElectronico, p.celular, p.fechaNacimiento, p.genero,
                  p.habilitado,p.borrado
        """  + fromSql.toString();

        Query dataQuery = entityManager.createNativeQuery(especialidadSql);
        parametros.forEach(dataQuery::setParameter);

        @SuppressWarnings("unchecked")
        List<Object[]> resultados = dataQuery.getResultList();
        List<PacienteDatatableDto> lista = resultados.stream()
                .map(fila -> new PacienteDatatableDto(
                        ((Number) fila[0]).intValue(),
                        (String) fila[1],
                        (String) fila[2],
                        (String) fila[3],
                        (String) fila[4],
                        (String) fila[5],
                        formatearFecha((LocalDate) fila[6]),
                        (String) fila[7],
                        (Boolean) fila[8],
                        (Boolean) fila[9]
                ))
                .toList();

        Map<String,Object> respuesta = new HashMap<>();
        respuesta.put("totalData",  totalData);
        respuesta.put("totalFiltered", totalFilteredData);
        respuesta.put("data", lista);
        return respuesta;
    }

    private static String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            return "";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy", Locale.forLanguageTag("es-MX"));
        String fechaFormateada = fecha.format(formatter);

        fechaFormateada = fechaFormateada.replace(".", "");
        return fechaFormateada.substring(0, 3)
                + fechaFormateada.substring(3, 4).toUpperCase()
                + fechaFormateada.substring(4);
    }
}
