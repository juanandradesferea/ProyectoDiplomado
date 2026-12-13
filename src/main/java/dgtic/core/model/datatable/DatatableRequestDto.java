package dgtic.core.model.datatable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DatatableRequestDto {
    //@NotNull
    Integer draw;
    //@NotNull
    //@Max(10)
    Integer start;
    //@NotNull
    Integer length;
    //@NotBlank
    //String search;

}
