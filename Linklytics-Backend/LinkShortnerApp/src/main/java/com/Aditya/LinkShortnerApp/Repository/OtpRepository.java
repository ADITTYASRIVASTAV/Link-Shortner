package com.Aditya.LinkShortnerApp.Repository;

import com.Aditya.LinkShortnerApp.Entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<OtpEntity, Long>
{
    Optional<OtpEntity> findTopByEmailAndPurposeAndVerifiedFalseOrderByCreatedAtDesc(
            String email, String purpose);

    void deleteByExpiresAtBefore(LocalDateTime dateTime);
}

