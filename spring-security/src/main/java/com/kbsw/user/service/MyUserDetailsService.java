package com.kbsw.user.service;

import com.kbsw.user.entity.MemberEntity;
import com.kbsw.user.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

/* 스프링 시큐리티의 인증을 담당하는 클래스
UserDetailsService 를 구현 => 시큐리티에서 DB의 사용자 정보를 가져오는 로직을 구성
* */
@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<MemberEntity> opt= memberRepository.findByEmail(email);
        System.out.println("opt===="+opt);
        opt.orElseThrow(()->new UsernameNotFoundException("인증에 실패했습니다. 아이디와 비밀번호를 확인하세요"));
        MemberEntity entity=opt.get();
        System.out.println("entity===="+entity);
        return entity;
    }
}
