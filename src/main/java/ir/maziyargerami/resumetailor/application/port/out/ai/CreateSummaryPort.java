package ir.maziyargerami.resumetailor.application.port.out.ai;

public interface CreateSummaryPort {

    String createSummary(String jobDescription, String currentSummary);
}
