package org.example.unplugchallengeservice.repository;

import org.example.unplugchallengeservice.entity.ChallengeLikeEntity;
import org.example.unplugchallengeservice.entity.LikeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeLikeRepository extends JpaRepository<ChallengeLikeEntity, LikeId> {
}
