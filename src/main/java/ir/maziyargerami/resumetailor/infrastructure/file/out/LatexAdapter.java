package ir.maziyargerami.resumetailor.infrastructure.file.out;

import ir.maziyargerami.resumetailor.application.port.out.resume.CreateResumePort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;

import static ir.maziyargerami.resumetailor.config.Constants.*;

@Slf4j
@Component
public class LatexAdapter implements CreateResumePort {

    @Override
    public File compile(Map<String, File> files) {

        try {
            copyFilesToLatexFolder(files);
        } catch (IOException e) {
            throw new RuntimeException("Copy tailored files problem" + e);
        }

        ProcessBuilder processBuilder = new ProcessBuilder(
                LATEX_COMMAND,
                LATEX_RESUME_FILE_NAME
        );

        processBuilder.directory(new File(LATEX_FOLDER));
        processBuilder.redirectErrorStream(true);

        try {
            log.info("Starting lualatex");

            Process process = processBuilder.start();

            log.info("lualatex process started");

            int exitCode = process.waitFor();

            String output = new String(
                    process.getInputStream().readAllBytes()
            );

            if (exitCode != 0) {
                throw new IllegalStateException(
                        "latex compilation failed: " + output
                );
            }

            return new File(
                    LATEX_FOLDER,
                    RESUME_FILE_NAME
            );

        } catch (IOException e) {
            throw new IllegalStateException(
                    "latex process start failed",
                    e
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "latex process interrupt", e);
        }
    }

    private void copyFilesToLatexFolder(Map<String, File> files) throws IOException {
        Path latexFolder = Path.of(LATEX_RESUME_FOLDER);

        for (Map.Entry<String, File> entry : files.entrySet()) {
            Files.copy(
                    entry.getValue().toPath(),
                    latexFolder.resolve(entry.getKey()),
                    StandardCopyOption.REPLACE_EXISTING
            );
        }
    }
}