package ir.maziyargerami.resumetailor.infrastructure.controller.in;

import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase;
import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase.Param;
import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
public class ResumeTailorRestController {

    private final ResumeTailorUseCase resumeTailorUseCase;

    @PostMapping("/tailor")
    public ResponseEntity<Result> tailor(@RequestBody ResumeTailorRequest request) {
        var result = resumeTailorUseCase.tailor(toParam(request));

        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    private Param toParam(ResumeTailorRequest request) {
        return Param.builder().jobTitle(request.jobTitle())
                .jobDescription(request.jobDescription()).build();
    }
}