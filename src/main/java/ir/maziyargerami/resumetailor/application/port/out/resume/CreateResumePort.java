package ir.maziyargerami.resumetailor.application.port.out.resume;

public interface CreateResumePort {

    String compile(Param param);

    record Param(String summary,
                 String skills,
                 String experiences,
                 String certificates) {
    }
}
