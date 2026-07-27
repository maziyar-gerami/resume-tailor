package ir.maziyargerami.resumetailor.application.port.in;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;

import java.io.File;

public interface ResumeTailorUseCase {

    File tailor(Param param);

    @Value
    class Param {

        @Nullable
        String jobTitle;

        @NotBlank(message = "Job description shouldn't be empty")
        String jobDescription;

        @Builder
        public Param(@Nullable String jobTitle, String jobDescription) {
            this.jobTitle = jobTitle;
            this.jobDescription = jobDescription;
        }
    }
}
