package com.kbsw.user.service;

import com.kbsw.user.dto.AddMemberDTO;
import com.kbsw.user.dto.ListMemberDTO;
import com.kbsw.user.dto.LoginRequestDTO;
import com.kbsw.user.entity.MemberEntity;
import com.kbsw.user.repository.MemberRepository;
import jakarta.inject.Inject;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service("memberService")
@Transactional
public class MemberServiceImpl implements MemberService{


    @Inject
    private BCryptPasswordEncoder passwordEncoder;

    @Inject //byType으로 주입 @Autowired와 동일
    private MemberRepository memberRepository;

    @Override
    public MemberEntity saveMember(AddMemberDTO user) {
        //DTO를 Entity로 변환하는 로직 필요함
        MemberEntity entity=MemberEntity.builder()
                .name(user.getName())
                .email(user.getEmail())
                .passwd(passwordEncoder.encode(user.getPasswd())) //비밀번호 암호화 처리해서 DB에 insert
                .role(user.getRole())
                .build(); //빌더 패턴

        MemberEntity createdEntity= memberRepository.save(entity);
        //System.out.println("새로 생성된 회원정보: "+createdEntity);
        return createdEntity;
    }

    @Override
    public List<ListMemberDTO> findAll() {
        List<MemberEntity> list=memberRepository.findAll();
        //respository에서 받은 엔티티 객체==> 표현계층에 전달할 때는 DTO로 변환
        List<ListMemberDTO> arrList=
                list.stream().map(entity->new ListMemberDTO(entity)).collect(Collectors.toList());
        return arrList;
    }

    @Override
    public void deleteMember(long id) {
        memberRepository.deleteById(id);//delete문 실행
    }

    @Override
    public ListMemberDTO findMemberById(long id) {
       Optional<MemberEntity> opt= memberRepository.findById(id);
       if(opt.isPresent()){
            MemberEntity entity=opt.get();
            return new ListMemberDTO(entity);
       }//if---
        throw new IllegalArgumentException("없는 회원번호에요");
    }

    //Service객체에 @Transactional 붙여준다  Dirty Checking
    @Override
    public MemberEntity updateMember(ListMemberDTO user) {
        //1. 회원번호로 회원정보 가져오기
        MemberEntity member= memberRepository.findById(user.getId())
                .orElseThrow(()->new IllegalArgumentException("해당 회원 없어요"));
        //회원이 있으면  MemberEntity를 반환하고, 없으면 orEleseThrow()메서드의 화살표 함수를 수행
        //2. 해당 엔티티의 정보를 수정(setter이용하던지, 수정처리하는 메서드를 만들어서 처리)
        member.setName(user.getName());
        member.setEmail(user.getEmail());
        member.setRole(user.getRole());
        //jpa가 더티 체킹하여 변경사항이 있으면 수정 처리함.
        //save()를 호출하지 않아도 자동 수정함
        return member;
    }

    @Override
    public List<ListMemberDTO> findMember(int findType, String findKeyword) {
        List<MemberEntity> list=null;
        switch(findType){
            case 1: list=memberRepository.findByNameLike("%"+findKeyword+"%");
                break;
            case 2: list=memberRepository.findByEmailContainingIgnoreCase(findKeyword);
                break;
            case 3: list=memberRepository.findByRoleIgnoreCase(findKeyword);
                break;
        }
        if(list!=null){
            return list.stream().map(entity->new ListMemberDTO(entity)).collect(Collectors.toList());
        }
        return null;
    }

    //로그인 회원인증 처리 ===> Spring Security에서는 필요없음. (UserDetailsService에서 알아서 함)
    @Override
    public ListMemberDTO loginCheck(LoginRequestDTO tmpUser){
        //1. 이메일로 db에서 회원정보 받아오기
        MemberEntity dbUser=memberRepository.findByEmail(tmpUser.getEmail())
                .orElseThrow(()-> new IllegalArgumentException("아이디 또는 비밀번호가 일치하지 않아요"));
        //2. tmpUser비밀번호와 dbUser의 비밀번호 일치여부 체크
        //***BCryptPasswordEncoder의 matches() 사용하여 체크하자*****
        if (!passwordEncoder.matches(tmpUser.getPasswd(), dbUser.getPasswd())) {
            throw new IllegalArgumentException("아이디 또는 비밀번호가 일치하지 않아요");
        }
        return new ListMemberDTO(dbUser);
    }//loginCheck---------------------
}//class end////////////////////////////////
