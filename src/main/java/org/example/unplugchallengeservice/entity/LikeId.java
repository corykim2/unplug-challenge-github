package org.example.unplugchallengeservice.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@EqualsAndHashCode
@Getter
@Setter
@NoArgsConstructor //생성자
@AllArgsConstructor //매개변수 생성자
public class LikeId implements Serializable {
    private Long userId;
    private Long challengeId;
}