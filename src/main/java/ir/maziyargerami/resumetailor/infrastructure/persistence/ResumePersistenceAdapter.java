package ir.maziyargerami.resumetailor.infrastructure.persistence;

import ir.maziyargerami.resumetailor.application.port.out.resume.LoadResumePort;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ResumePersistenceAdapter implements LoadResumePort {

    private final ResumeRepository repository;

    @Override
    @Builder
    public Result load(String id) {
        var entity = repository.findById(UUID.fromString(id)).orElseThrow();
        return Result.builder()
                .summary(entity.getSummary())
                .skills(entity.getSkills())
                .experiences(entity.getExperiences())
                .certificates(entity.getCertificates()).build();
    }
}
