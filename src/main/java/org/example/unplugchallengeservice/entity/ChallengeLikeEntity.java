package org.example.unplugchallengeservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="Like_challenge_table")
public class ChallengeLikeEntity {
    @EmbeddedId
    private ParticipatingId participatingId;
    //복합키 클래스 데려와서 쓰는 거임

    // 외래키 매핑 (복합키와 연결)
    @MapsId("challengeId") // ParticipatingId.userId 를 매핑
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "challenge_id") // FK 컬럼명
    private ChallengeEntity challengeEntity;
}