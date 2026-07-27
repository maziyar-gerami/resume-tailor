package ir.maziyargerami.resumetailor.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ResumeRepository extends JpaRepository<ResumeEntity, UUID> {
}