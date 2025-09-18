package org.example.unplugchallengeservice.repository;

import org.example.unplugchallengeservice.entity.ChallengeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeRepository extends JpaRepository<ChallengeEntity, Long> {
}
