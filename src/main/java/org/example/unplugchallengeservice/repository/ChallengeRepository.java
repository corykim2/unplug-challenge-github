package org.example.unplugchallengeservice.repository;

import org.example.unplugchallengeservice.dto.ChallengeDTO;
import org.example.unplugchallengeservice.entity.ChallengeEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ChallengeRepository extends JpaRepository<ChallengeEntity, Long> {
    @Query("""
        SELECT new org.example.unplugchallengeservice.dto.ChallengeDTO(
            c.id,
            c.challengeName,
            c.challengeIntroduction,
            c.createdTime,
            c.imageUrl,
            (SELECT COUNT(cl) FROM ChallengeLikeEntity cl WHERE cl.challenge.id = c.id),
            (SELECT COUNT(cc) FROM ChallengeCommentEntity cc WHERE cc.challenge.id = c.id),
            (SELECT COUNT(cp) FROM ChallengeParticipatingEntity cp WHERE cp.challenge.id = c.id)
        )
        FROM ChallengeEntity c
        WHERE (:lastId IS NULL OR c.id < :lastId)
          AND c.id NOT IN (
              SELECT cp.challenge.id FROM ChallengeParticipatingEntity cp
              WHERE cp.user.id = :userId
          )
        ORDER BY c.id DESC
        """)
    List<ChallengeDTO> findUsableChallengesDTO(
            @Param("lastId") Long lastId,
            @Param("userId") Long userId,
            Pageable pageable
    );
}