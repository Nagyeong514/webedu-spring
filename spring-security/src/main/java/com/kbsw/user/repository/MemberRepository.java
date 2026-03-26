package com.kbsw.user.repository;

import com.kbsw.user.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
    //save(), findAll(), findById(), deleteAll(), deleteById() : 기본 제공 메서드

    //Query Method : 조회 find...By, read...By, get...By, query...By
    List<MemberEntity> findByName(String name);
    //select * from spring_user where name = ?
    Optional<MemberEntity> findByEmail(String email);
    //select * from spring_user where email = ?

    List<MemberEntity> findByIdGreaterThan(Long id);
    //select * from spring_user where id > ?

    List<MemberEntity> findByIdLessThanEqual(Long id);
    //select * from spring_user where id <= ?

    List<MemberEntity> findByNameAndEmail(String name, String email);
    //select * from spring_user where name =? and email=?

    List<MemberEntity> findByNameLike(String name);
    //select * from spring_user where name like '%name%'

    //대소문자 구분하지 않고 like검색
    List<MemberEntity> findByEmailContainingIgnoreCase(String email);
    //select * from spring_user where email like '%name%'
    List<MemberEntity> findByRoleIgnoreCase(String role);

}


