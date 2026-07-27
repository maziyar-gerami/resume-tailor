package ir.maziyargerami.resumetailor.infrastructure.controller.in;

import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase;
import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase.Param;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
public class ResumeTailorRestController {

    private final ResumeTailorUseCase resumeTailorUseCase;

    @PostMapping("/tailor")
    public ResponseEntity<Void> tailor(@RequestBody ResumeTailorRequest request) {
        resumeTailorUseCase.tailor(toParam(request));

        return ResponseEntity.ok().build();
    }

    private Param toParam(ResumeTailorRequest request) {
        return Param.builder().jobTitle(request.jobTitle())
                .jobDescription(request.jobDescription()).build();
    }
}