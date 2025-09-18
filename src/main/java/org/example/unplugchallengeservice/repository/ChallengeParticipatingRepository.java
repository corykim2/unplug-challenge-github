package org.example.unplugchallengeservice.repository;

import org.example.unplugchallengeservice.entity.ChallengeParticipatingEntity;
import org.example.unplugchallengeservice.entity.ParticipatingId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeParticipatingRepository extends JpaRepository<ChallengeParticipatingEntity, ParticipatingId> {
}
