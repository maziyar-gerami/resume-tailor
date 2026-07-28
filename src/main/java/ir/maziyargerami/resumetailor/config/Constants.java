package ir.maziyargerami.resumetailor.config;

import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class Constants {

    public static final String MY_RESUME_ID = "00000000-0000-0000-0000-000000000000";

    public static final String SUMMARY_FILE_NAME = "summary.tex";
    public static final String SKILLS_FILE_NAME = "skills.tex";
    public static final String EXPERIENCES_FILE_NAME = "experience.tex";
    public static final String CERTIFICATES_FILE_NAME = "certificates.tex";

    public static final String LATEX_FOLDER = "latex-resume-file";
    public static final String LATEX_RESUME_FOLDER = "latex-resume-file/resume";
    public static final String LATEX_COMMAND = "lualatex";
    public static final String LATEX_RESUME_FILE_NAME = "resume.tex";
    public static final String RESUME_FILE_NAME = "resume.pdf";

}
