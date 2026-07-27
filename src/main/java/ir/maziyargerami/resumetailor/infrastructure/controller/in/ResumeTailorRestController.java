package ir.maziyargerami.resumetailor.infrastructure.controller.in;

import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase;
import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase.Param;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
public class ResumeTailorRestController {

    private final ResumeTailorUseCase resumeTailorUseCase;

    @PostMapping("/tailor")
    public ResponseEntity<Resource> tailor(@RequestBody ResumeTailorRequest request) {
        File file = resumeTailorUseCase.tailor(toParam(request));
        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getName() + "\"")
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    private Param toParam(ResumeTailorRequest request) {
        return Param.builder().jobTitle(request.jobTitle())
                .jobDescription(request.jobDescription()).build();
    }
}