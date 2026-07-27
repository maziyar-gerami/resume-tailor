package ir.maziyargerami.resumetailor.application.port.out.resume;

import lombok.Builder;

public interface LoadResumePort {

    Result load(String id);

    @Builder
    record Result(String summary,
                  String skills,
                  String experiences,
                  String certificates) {
    }
}
