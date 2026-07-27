package ir.maziyargerami.resumetailor.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Table(name = "rt_resume")
public class ResumeEntity {

    @Id
    private UUID id;

    @Column(columnDefinition = "text", nullable = false)
    private String skills;

    @Column(columnDefinition = "text", nullable = false)
    private String experiences;

    @Column(columnDefinition = "text", nullable = false)
    private String summary;

    @Column(columnDefinition = "text", nullable = false)
    private String certificates;

    private LocalDateTime createdAt;

    private LocalDateTime modifiedAt;
}