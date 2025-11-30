package backend;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PdfRequestBody {

    @JsonProperty
    String id;
}
