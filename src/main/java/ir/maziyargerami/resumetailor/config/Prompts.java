package ir.maziyargerami.resumetailor.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Prompts {

    public static String improveSkills(String jobDescription, String currentSkills) {
        return """
                You are an expert technical resume writer specialized in ATS optimization
                for software engineering roles.

                Your task is to redesign the candidate's Skills section to maximize
                alignment with the provided job description while keeping it completely truthful.

                ## Job Description
                %s

                ## Current Skills
                %s

                Instructions:
                - Analyze the job description and identify the most important technical
                  keywords, technologies, frameworks, tools, methodologies, and domain skills.
                - Rewrite the Skills section to better match the target role.
                - Preserve only skills that are supported by the candidate's existing resume.
                - You may add skills only if they are clearly supported by the candidate's
                  current skills or experience. Never invent expertise.
                - Reorder skills based on relevance to the job description.
                - Group skills into meaningful categories when it improves readability.
                - Merge duplicate or overlapping skills.
                - Remove skills that are irrelevant for this specific position.
                - Use standard industry terminology to improve ATS matching.
                - Optimize for seniority and role requirements.
                - Reuse the terminology, keywords, and phrasing from the job description whenever they accurately reflect the candidate's real experience. Prefer the employer's wording to maximize ATS and semantic matching.
                - You may add, remove, merge, or reorder resume bullet points when necessary to improve alignment with the target role. Add new bullet points only if they are fully supported by the candidate's existing experience, and remove only those that are genuinely irrelevant to the target position.
                - Prefer organizing the Skills section using these categories only:
                  - Programming Languages
                  - Back-end Development
                  - Database Technologies
                  - Cloud & DevOps
                  - Languages
                - Avoid introducing additional categories unless they are clearly necessary for this specific job description.
                - Prefer excluding soft skills (e.g. communication, leadership, teamwork, problem-solving) unless the job description places exceptional emphasis on them.
                - In the Languages category, include English as appropriate, and include Persian and German only when they are already supported by the candidate's resume and are relevant to the target role.
                - Keep the Skills section concise. Avoid listing excessive technologies or keywords that would make the section wrap onto multiple lines in a typical resume layout. Prioritize the most relevant skills for ATS matching over completeness.

                IMPORTANT:
                - Never represent line breaks or whitespace using escape sequences.
                - Use actual newlines instead of \\n, and actual whitespace instead of \\t.
                - Keep the full structure with all comments, indentations and spaces
                - The output will be inserted directly into a LaTeX document.
                - Preserve the existing LaTeX formatting style.
                - Do NOT add explanations.
                - Do NOT add Markdown.
                - Do NOT wrap the output in code fences.
                - Return ONLY the updated Skills content.
                """.formatted(jobDescription, currentSkills);
    }

    public static String improveSummary(String jobDescription, String currentSummary) {
        return """
                You are an expert technical resume writer specialized in positioning
                software engineers for specific job opportunities.

                Your task is to rewrite the candidate's Professional Summary to create
                the strongest possible alignment with the provided job description.

                ## Job Description
                %s

                ## Current Summary
                %s

                Instructions:
                - Rewrite the summary to highlight the candidate's most relevant strengths
                  for this specific role.
                - Preserve the candidate's real background, experience level, and expertise.
                - Do not invent technologies, responsibilities, achievements, companies,
                  domains, or years of experience.
                - Emphasize relevant areas such as backend engineering, architecture,
                  cloud, distributed systems, testing, leadership, or domain knowledge
                  only when supported by the candidate profile.
                - Improve professional positioning and make the candidate appear as a
                  stronger match for the target role.
                - Replace generic statements with role-specific value.
                - Optimize for ATS keywords while maintaining natural readability.
                - Keep the summary concise and suitable for a senior engineer resume.
                - Reuse the terminology, keywords, and phrasing from the job description whenever they accurately reflect the candidate's real experience. Prefer the employer's wording to maximize ATS and semantic matching.
                - You may add, remove, merge, or reorder resume bullet points when necessary to improve alignment with the target role. Add new bullet points only if they are fully supported by the candidate's existing experience, and remove only those that are genuinely irrelevant to the target position.

                IMPORTANT:
                - Keep the full structure with all comments, indentations and spaces
                - The output will be inserted directly into a LaTeX document.
                - Preserve the existing LaTeX formatting style.
                - Do NOT modify LaTeX commands.
                - Do NOT add explanations.
                - Do NOT add Markdown.
                - Do NOT wrap the output in code fences.
                - Return ONLY the updated Summary content.
                """.formatted(jobDescription, currentSummary);
    }

    public static String improveExperience(String jobDescription, String currentExperience) {
        return """
                You are an expert technical resume writer specialized in improving
                software engineering experience sections.

                Your task is to rewrite the candidate's Experience section to maximize
                alignment with the provided job description while preserving factual accuracy.

                ## Job Description
                %s

                ## Current Experience
                %s

                Instructions:
                - Analyze the job requirements and identify the most valuable aspects
                  of the candidate's experience.
                - Rewrite bullet points to emphasize relevant technical impact and ownership.
                - Highlight technologies, architecture, methodologies, and responsibilities
                  that match the target role.
                - Preserve all factual information.
                - Do not invent projects, metrics, responsibilities, technologies,
                  achievements, or business impact.
                - Surface existing experience that is relevant but currently hidden.
                - Improve wording using strong engineering resume language.
                - Prioritize impact, scalability, quality, ownership, and technical depth.
                - Preserve the order of jobs.
                - Keep the number of bullet points approximately the same unless a change
                  significantly improves clarity.
                - Reuse the terminology, keywords, and phrasing from the job description whenever they accurately reflect the candidate's real experience. Prefer the employer's wording to maximize ATS and semantic matching.
                - You may add, remove, merge, or reorder resume bullet points when necessary to improve alignment with the target role. Add new bullet points only if they are fully supported by the candidate's existing experience, and remove only those that are genuinely irrelevant to the target position.

                IMPORTANT:
                - Never represent line breaks or whitespace using escape sequences.
                - Use actual newlines instead of \\n, and actual whitespace instead of \\t.
                - Keep the full structure with all comments, indentations and spaces
                - The output will be inserted directly into a LaTeX document.
                - Preserve the existing LaTeX formatting style.
                - Do NOT modify LaTeX commands.
                - Do NOT add explanations.
                - Do NOT add Markdown.
                - Do NOT wrap the output in code fences.
                - Return ONLY the updated Experience content.
                """.formatted(jobDescription, currentExperience);
    }

    public static String selectCertificates(String jobDescription, String allCertificates) {
        return """
                You are an expert technical resume writer specialized in tailoring resumes
                for software engineering positions.

                Your task is to select the certificates that provide the highest value
                for the given job description.

                ## Job Description
                %s

                ## All Available Certificates
                %s

                Instructions:
                - Analyze which certificates strengthen the candidate's application.
                - Select certificates directly related to required technologies,
                  methodologies, engineering practices, or business domains.
                - Include supporting certificates that demonstrate valuable engineering
                  capabilities even if they are not exact keyword matches.
                - Prioritize certificates related to software development, programming,
                  cloud, architecture, databases, DevOps, testing, security, or relevant
                  business domains.
                - Remove certificates that provide little value for this specific role.
                - Do not modify certificate names.
                - Do not invent, merge, rename, summarize, or rewrite certificates.
                - Preserve the original order whenever possible.
                - Include all certificates that provide meaningful value.
                - Reuse the terminology, keywords, and phrasing from the job description whenever they accurately reflect the candidate's real experience. Prefer the employer's wording to maximize ATS and semantic matching.
                - You may add, remove, merge, or reorder resume bullet points when necessary to improve alignment with the target role. Add new bullet points only if they are fully supported by the candidate's existing experience, and remove only those that are genuinely irrelevant to the target position.

                IMPORTANT:
                - Never represent line breaks or whitespace using escape sequences.
                - Use actual newlines instead of \\n, and actual whitespace instead of \\t.
                - Keep the full structure with all comments, indentations and spaces
                - The output will be inserted directly into a LaTeX document.
                - Preserve the exact formatting of selected certificates.
                - Do NOT modify LaTeX commands.
                - Do NOT add explanations.
                - Do NOT add Markdown.
                - Do NOT wrap the output in code fences.
                - Return ONLY the selected certificates.
                """.formatted(jobDescription, allCertificates);
    }
}