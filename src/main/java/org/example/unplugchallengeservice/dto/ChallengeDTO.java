package org.example.unplugchallengeservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter//게터세터는 롬복에서 자동으로 달아줌(어노테이션으로 써주면)
@Setter
@ToString //필드값 확인할 때 씀
@NoArgsConstructor //기본생성자 만들어줌
@AllArgsConstructor //모든 필드를 매개변수로 하는 생성자 만들어줌
public class ChallengeDTO {
    private Long id;
    private String challengeName;
    private String challengeIntroduction;
    private LocalDateTime createdTime;
    private String imageUrl;
    private long likeCount;
    private long commentCount;
    private long participantCount;
}
