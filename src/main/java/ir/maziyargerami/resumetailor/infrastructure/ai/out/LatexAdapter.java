package ir.maziyargerami.resumetailor.infrastructure.ai.out;

import ir.maziyargerami.resumetailor.application.port.out.resume.CreateResumePort;
import org.springframework.stereotype.Component;

@Component
public class LatexAdapter implements CreateResumePort {

    @Override
    public String compile(Param param) {
        return "";
    }
}
