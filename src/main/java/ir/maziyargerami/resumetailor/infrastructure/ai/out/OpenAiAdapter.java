package ir.maziyargerami.resumetailor.infrastructure.ai.out;

import ir.maziyargerami.resumetailor.application.port.out.ai.CreateExperiencesPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateSkillsPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateSummaryPort;
import ir.maziyargerami.resumetailor.application.port.out.ai.CreateCertificatesPort;
import ir.maziyargerami.resumetailor.config.Prompts;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OpenAiAdapter implements
        CreateSummaryPort,
        CreateSkillsPort,
        CreateExperiencesPort,
        CreateCertificatesPort {

    private final ChatClient chatClient;

    public OpenAiAdapter(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public String createExperiences(String jobDescription, String currentExperiences) {
        String prompt = Prompts.improveExperience(jobDescription, currentExperiences);
        return executePrompt(prompt);
    }

    @Override
    public String createSkills(String jobDescription, String currentSkills) {
        String prompt = Prompts.improveSkills(jobDescription, currentSkills);
        return executePrompt(prompt);
    }

    @Override
    public String createSummary(String jobDescription, String currentSummary) {
        String prompt = Prompts.improveSummary(jobDescription, currentSummary);
        return executePrompt(prompt);
    }

    @Override
    public String createCertificates(String jobDescription, String allCertificates) {
        String prompt = Prompts.selectCertificates(jobDescription, allCertificates);
        return executePrompt(prompt);
    }

    private String executePrompt(String prompt) {
        return chatClient
                .prompt()
                .user(prompt)
                .call()
                .content();
    }
}