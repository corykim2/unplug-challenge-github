package org.example.unplugchallengeservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="Participating_challenge_table")
public class ChallengeParticipatingEntity {
    @EmbeddedId
    private ParticipatingId participatingId;
    //복합키 클래스 데려와서 쓰는 거임

    @Column
    private boolean state; //원시타입이라 true false만 가능, null 불가능

    // 외래키 매핑 (복합키와 연결)
    @MapsId("challengeId") // ParticipatingId.userId 를 매핑
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "challenge_id") // FK 컬럼명
    private ChallengeEntity challengeEntity;
}
