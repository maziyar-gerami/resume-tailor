package ir.maziyargerami.resumetailor.application.service;

import ir.maziyargerami.resumetailor.application.port.in.ResumeTailorUseCase;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateExperiencesPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateSkillsPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateSummaryPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateCertificatesPort;
import ir.maziyargerami.resumetailor.application.port.out.resume.CreateResumePort;
import ir.maziyargerami.resumetailor.application.port.out.resume.LoadResumePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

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
    private final CreateResumePort createResumePort;

    @Override
    public File tailor(Param param) {

        var resume = loadResumePort.load(MY_RESUME_ID);
        var jobDescription = param.getJobDescription();

        var summaryFuture = CompletableFuture.supplyAsync(() -> createSummaryPort.createSummary(jobDescription, resume.summary()));
        var skillsFuture = CompletableFuture.supplyAsync(() -> createSkillsPort.createSkills(jobDescription, resume.skills()));
        var experiencesFuture = CompletableFuture.supplyAsync(() ->createExperiencesPort.createExperiences(jobDescription, resume.experiences()));
        var certificatesFuture = CompletableFuture.supplyAsync(() ->createCertificatesPort.createCertificates(jobDescription, resume.certificates()));

        String tailoredSummary = summaryFuture.join();
        String tailoredSkills = skillsFuture.join();
        String tailoredExperiences = experiencesFuture.join();
        String tailoredCertificates = certificatesFuture.join();

        Map<String, File> files = createFiles(tailoredSummary, tailoredSkills, tailoredExperiences, tailoredCertificates);

        try {
            writeFiles(tailoredSummary, tailoredSkills, tailoredExperiences, tailoredCertificates);
        } catch (IOException e) {
            throw new RuntimeException("failed to write files" + e);
        }

        return createResumePort.compile(files);
    }

    private Map<String, File> createFiles(
            String tailoredSummary,
            String tailoredSkills,
            String tailoredExperiences,
            String tailoredCertificates) {

        Map<String, File> files = new HashMap<>();

        files.put(SUMMARY_FILE_NAME, createFile(SUMMARY_FILE_NAME, tailoredSummary));
        files.put(SKILLS_FILE_NAME, createFile(SKILLS_FILE_NAME, tailoredSkills));
        files.put(EXPERIENCES_FILE_NAME, createFile(EXPERIENCES_FILE_NAME, tailoredExperiences));
        files.put(CERTIFICATES_FILE_NAME, createFile(CERTIFICATES_FILE_NAME, tailoredCertificates));

        return files;
    }

    private File createFile(String fileName, String content) {
        try {
            File file = new File(LATEX_FOLDER, fileName);
            Files.writeString(
                    file.toPath(),
                    content,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );
            return file;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to create file: " + fileName, e);
        }
    }

    private static void writeFiles(String tailoredSummary, String tailoredSkills, String tailoredExperiences, String tailoredCertificates) throws IOException {
        writeString(Path.of(SUMMARY_FILE_NAME), tailoredSummary);
        writeString(Path.of(SKILLS_FILE_NAME), tailoredSkills);
        writeString(Path.of(EXPERIENCES_FILE_NAME), tailoredExperiences);
        writeString(Path.of(CERTIFICATES_FILE_NAME), tailoredCertificates);
    }
}