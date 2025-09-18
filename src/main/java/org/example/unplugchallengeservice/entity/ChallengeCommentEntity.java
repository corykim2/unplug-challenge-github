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
@Table(name="challenge_comment_table")
public class ChallengeCommentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 외래키 매핑 (복합키와 연결)
    @MapsId("challengeId") // ParticipatingId.userId 를 매핑
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "challenge_id") // FK 컬럼명
    private ChallengeEntity challengeEntity;

    @Column
    private Long writterId; //유저 id 저장

    @Column
    private String content;

    @CreationTimestamp
    @Column
    private LocalDateTime createdTime;

    // 부모 댓글
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id") // 자기 자신의 PK를 FK로 사용
    private ChallengeCommentEntity challengeCommentEntity;

    // 자식 댓글
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChallengeCommentEntity> ChallengeCommentEntityList = new ArrayList<>();
}
