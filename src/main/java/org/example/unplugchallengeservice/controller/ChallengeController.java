package org.example.unplugchallengeservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.unplugchallengeservice.dto.ChallengeDTO;
import org.example.unplugchallengeservice.service.ChallengeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor // final로 선언된 필드만을 파라미터로 받는 생성자를 자동으로 만들어주는 롬복 어노테이션
// 서비스/리포지토리 등 의존성 주입(DI)**을 편리하게 할 때 사용 -> boardService 생성자 만들어주는 거임
@RequestMapping("/board") //먼저 board로 시작하는 애들을 이 컨트롤러가 받음. 이후 그 이하의 주소를 각 매핑값에 일치하는 매서드를 호출
public class ChallengeController {
    private final ChallengeService challengeService;

    //[사용자가 챌린지를 둘러봄] -> 페이징,
    //  /challenges?lastId=21&userId=3   or    /challenges?userId=3
    @GetMapping("/challenges")
    public ResponseEntity<List<ChallengeDTO>> getChallenge(
            @RequestParam(required = false) Long lastId,
            @RequestParam Long userId
    ) {
        List<ChallengeDTO> challenges = challengeService.findUsableChallenges(lastId, userId);
        return ResponseEntity.ok(challenges);
    }

    //[사용자가 챌린지를 선택해서 시작]

    //[사용자가 챌린지를 완료함]

    //[사용자가 챌린지에 좋아요 표시]

    //[사용자가 챌린지에 좋아요 취소]

    //[사용자가 챌린지에 댓글 달기]

    //[사용자가 챌린지에 대댓글 달기]


    //여기부터 모임
    //[사용자가 모임에 사용할 챌린지를 둘러봄]
    @GetMapping("/groupChallenges")
    public String getGroupChallenge() {
        return "json";
    }

    //[모임이 챌린지를 선택해서 시작]
}
