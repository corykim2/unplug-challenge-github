package org.example.unplugchallengeservice.repository;

import org.example.unplugchallengeservice.entity.ChallengeCommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeCommentRepository extends JpaRepository<ChallengeCommentEntity, Long> {
}
