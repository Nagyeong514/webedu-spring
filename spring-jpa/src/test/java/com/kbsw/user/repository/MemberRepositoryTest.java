package com.kbsw.user.repository;

import com.kbsw.spring_jpa.SpringJpaApplication;
import com.kbsw.user.entity.MemberEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


//단위 테스트
@SpringBootTest(classes = SpringJpaApplication.class)
@Transactional  //테스트를 마치면 rollback을 함
@Rollback(value = false)//rollback하지 못하게 설정해야 db에서 테스트 결과 확인 가능
class MemberRepositoryTest {

    @Autowired  //byType으로 주입
    //@Inject  //byType으로 주입
    private MemberRepository memberRepository;

    @BeforeEach //모든 테스트 수행 이전에 한번씩 수행됨
    public void print(){
        System.out.println("*".repeat(100));
    }

    @Test
    public void testMemberCreate(){
        MemberEntity m1=new MemberEntity(null,"김철수","kim1@a.b.c",
                "111","USER",null,null);
        MemberEntity m2=new MemberEntity(null,"최철수","choi1@a.b.c",
                "111","USER",null,null);
        MemberEntity m3=new MemberEntity(null,"홍철수","hong1@a.b.c",
                "111","USER",null,null);
        memberRepository.save(m1); //insert문을 수행함
        memberRepository.save(m2);
        memberRepository.save(m3);
        //조회
        List<MemberEntity> list=memberRepository.findAll();
        assertThat(list.size()).isEqualTo(3);
        list.stream().forEach(System.out::println);
    }
    @Test
    public void 이름으로_검색_테스트(){
         List<MemberEntity> list=memberRepository.findByName("최철수");
         //list.stream().forEach(System.out::println);
        list.stream().forEach(user->{
            System.out.println(user.getName()+"\t"+user.getEmail());
        });
    }

    @Test
    public void 이메일_검색_테스트(){
        //List<MemberEntity> list=memberRepository.findByEmail("admin@a.b.c");
        List<MemberEntity> list=memberRepository.findByEmailContainingIgnoreCase("a.b.c");
        list.stream().forEach(System.out::println);
    }

    @Test
    public void 아이디_검색_테스트(){
        List<MemberEntity> list=memberRepository.findByIdGreaterThan(3L);
        list.stream().forEach(System.out::println);
        System.out.println("-----------------------------------------");
        list=memberRepository.findByIdLessThanEqual(3L);
        list.stream().forEach(System.out::println);
    }

}






