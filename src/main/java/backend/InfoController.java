package backend;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.InputStream;

@Slf4j
@RestController
@RequestMapping(path = "api/v1/info")
@RequiredArgsConstructor
@CrossOrigin
public class InfoController {

    @GetMapping(path = "/hello")
    public String getInfo(){
        return "Hello World";
    }

    @PostMapping(path = "/pdf")
    public ResponseEntity<Resource> getPdf(@RequestBody PdfRequestBody pdfRequestBody) throws IOException {
        ClassPathResource resource = new ClassPathResource("file.pdf");
        try(InputStream inputStream = resource.getInputStream()){
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"file.pdf\"")
                    .body(new ByteArrayResource(inputStream.readAllBytes()));
        }
    }
}
