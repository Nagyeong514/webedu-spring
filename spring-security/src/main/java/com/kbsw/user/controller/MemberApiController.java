package com.kbsw.user.controller;

import com.kbsw.user.dto.AddMemberDTO;
import com.kbsw.user.dto.ResponseDTO;
import com.kbsw.user.entity.MemberEntity;
import com.kbsw.user.service.MemberService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController //Restful 방식의 서비스를 지원하는 어노테이션  @Controller + @ResponseBody 합친 컨트롤러
@RequestMapping("/api/users")
@Slf4j
public class MemberApiController {

    //@Inject //byType
    @Resource(name="memberService") //byName으로 주입
    private MemberService memberService;

    @PostMapping("")
    public ResponseEntity<ResponseDTO> signup(@RequestBody AddMemberDTO user){
        //파라미터 데이터를 json유형으로 보낼 때는 @RequestBody를 붙여준다
        log.info("user==={}", user);
        log.info("memberService={}", memberService);
        MemberEntity newMember=memberService.saveMember(user);
        String result=(newMember!=null)? "success":"fail";
        String msg=(newMember!=null)? "회원가입 성공-로그인으로 이동합니다":"회원가입 실패-이메일 중복 확인하세요";

        ResponseDTO res=new ResponseDTO(result,msg);
        return ResponseEntity.ok().body(res);//200 OK
    }

    @GetMapping("")
    public ResponseEntity<MemberEntity> getMembers(){

        MemberEntity user=new MemberEntity(1L,"김테스트","test@a.b.c",
                "111","USER",null,null);
        return ResponseEntity.status(200).body(user);
    }




}
