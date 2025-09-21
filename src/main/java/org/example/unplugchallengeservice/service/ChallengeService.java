package org.example.unplugchallengeservice.service;

import lombok.RequiredArgsConstructor;
import org.example.unplugchallengeservice.dto.ChallengeDTO;
import org.example.unplugchallengeservice.repository.ChallengeCommentRepository;
import org.example.unplugchallengeservice.repository.ChallengeLikeRepository;
import org.example.unplugchallengeservice.repository.ChallengeParticipatingRepository;
import org.example.unplugchallengeservice.repository.ChallengeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor //여기도 생성자 자동으로 만들어줌
public class ChallengeService {
    private final ChallengeCommentRepository challengeCommentRepository;
    private final ChallengeLikeRepository challengeLikeRepository;
    private final ChallengeParticipatingRepository challengeParticipatingRepository;
    private final ChallengeRepository challengeRepository;

    //참여 가능한 모든 챌린지 탐색
    public List<ChallengeDTO> findUsableChallenges(Long lastId, Long userId) {
        int size = 20;
        Pageable pageable = PageRequest.of(0, size);
        return challengeRepository.findUsableChallengesDTO(lastId, userId, pageable);
    }
}
