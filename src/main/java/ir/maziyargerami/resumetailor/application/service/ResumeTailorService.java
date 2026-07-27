package ir.maziyargerami.resumetailor.application.service;

import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateExperiencesPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateSkillsPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateSummaryPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateCertificatesPort;
import ir.maziyargerami.resumetailor.application.port.out.resume.LoadResumePort;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Path;

import static ir.maziyargerami.resumetailor.config.Constants.*;
import static java.nio.file.Files.writeString;

@Service
@Transactional
@RequiredArgsConstructor
public class ResumeTailorService implements ResumeTailorUseCase {

    private final LoadResumePort loadResumePort;

    private final CreateSummaryPort createSummaryPort;
    private final CreateSkillsPort createSkillsPort;
    private final CreateExperiencesPort createExperiencesPort;
    private final CreateCertificatesPort createCertificatesPort;

    @SneakyThrows
    @Override
    public Result tailor(Param param) {

        var resume = loadResumePort.load(MY_RESUME_ID);

        var jobDescription = param.getJobDescription();

        var tailoredSummary = createSummaryPort.createSummary(jobDescription, resume.summary());
        var tailoredSkills = createSkillsPort.createSkills(jobDescription, resume.skills());
        var tailoredExperiences = createExperiencesPort.createExperiences(jobDescription, resume.experiences());
        var tailoredCertificates = createCertificatesPort.createCertificates(jobDescription, resume.certificates());

        writeFiles(tailoredSummary, tailoredSkills, tailoredExperiences, tailoredCertificates);

        return new Result(
                tailoredSummary,
                tailoredSkills,
                tailoredExperiences,
                tailoredCertificates);
    }

    private static void writeFiles(String tailoredSummary, String tailoredSkills, String tailoredExperiences, String tailoredCertificates) throws IOException {
        writeString(Path.of(SUMMARY_FILE_NAME), tailoredSummary);
        writeString(Path.of(SKILLS_FILE_NAME), tailoredSkills);
        writeString(Path.of(EXPERIENCES_FILE_NAME), tailoredExperiences);
        writeString(Path.of(CERTIFICATES_FILE_NAME), tailoredCertificates);
    }
}