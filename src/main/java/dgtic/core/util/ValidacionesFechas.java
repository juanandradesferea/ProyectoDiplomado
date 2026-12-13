package dgtic.core.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.Map;

public class ValidacionesFechas {

    private static final Map<Long, String> MESES = Map.ofEntries(
            Map.entry(1L, "Ene"), Map.entry(2L, "Feb"), Map.entry(3L, "Mar"),
            Map.entry(4L, "Abr"), Map.entry(5L, "May"), Map.entry(6L, "Jun"),
            Map.entry(7L, "Jul"), Map.entry(8L, "Ago"), Map.entry(9L, "Sep"),
            Map.entry(10L, "Oct"), Map.entry(11L, "Nov"), Map.entry(12L, "Dic")
    );

    private static final DateTimeFormatter FORMATTER_ESTRICTO = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()
            .appendPattern("dd/")
            .appendText(ChronoField.MONTH_OF_YEAR, MESES)
            .appendPattern("/uuuu")
            .toFormatter()
            .withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter FORMATTER_FECHA = new DateTimeFormatterBuilder()
            .appendPattern("dd/")
            .appendText(ChronoField.MONTH_OF_YEAR, MESES)
            .appendPattern("/yyyy")
            .toFormatter();

    private static final DateTimeFormatter FORMATTER_FECHA_HORA = new DateTimeFormatterBuilder()
            .appendPattern("dd/")
            .appendText(ChronoField.MONTH_OF_YEAR, MESES)
            .appendPattern("/yyyy HH:mm")
            .toFormatter();

    public static LocalDate validarYConvertirFecha(String fechaTexto, String campoNombre) {
        if (fechaTexto == null || fechaTexto.isBlank()) {
            throw new IllegalArgumentException("El campo " + campoNombre + " es obligatorio");
        }

        try {
            return LocalDate.parse(fechaTexto.trim(), FORMATTER_ESTRICTO);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("El campo " + campoNombre + " '" + fechaTexto + "' no es válida o no cumple el formato dd/MMM/yyyy");
        }
    }

    public static String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            return "-";
        }
        return fecha.format(FORMATTER_FECHA);
    }

    public static String formatearFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) {
            return "-";
        }
        return fechaHora.format(FORMATTER_FECHA_HORA);
    }
}