package org.example.unplugchallengeservice.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

//복합키 구현을 위한 클래스임
@Embeddable
@EqualsAndHashCode
@Getter
@Setter
@NoArgsConstructor //생성자
@AllArgsConstructor //매개변수 생성자
public class ParticipatingId implements Serializable {
    private Long userId;
    private Long challengeId;
}