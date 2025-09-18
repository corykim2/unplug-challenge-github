package org.example.unplugchallengeservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="challenge_table")
public class ChallengeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String challengeName;

    @Column
    private String challengeIntroduction;

    @CreationTimestamp
    @Column
    private LocalDateTime createdTime;

    @Column
    private String imageUrl;

    @Column
    private Long createrId;

    // 1:N - 좋아요
    @OneToMany(mappedBy = "challengeEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChallengeLikeEntity> challengeLikeEntityList = new ArrayList<>();

    // 1:N - 댓글
    @OneToMany(mappedBy = "challengeEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChallengeCommentEntity> challengeCommentEntityList = new ArrayList<>();

    // 1:N - 참여
    @OneToMany(mappedBy = "challengeEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChallengeParticipatingEntity> challengeParticipatingEntityList = new ArrayList<>();
}
