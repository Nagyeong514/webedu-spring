package com.kbsw.user.service;

import com.kbsw.user.dto.AddMemberDTO;
import com.kbsw.user.dto.ListMemberDTO;
import com.kbsw.user.dto.LoginRequestDTO;
import com.kbsw.user.entity.MemberEntity;

import java.util.List;

public interface MemberService {

    MemberEntity saveMember(AddMemberDTO user);
    List<ListMemberDTO> findAll();

    void deleteMember(long id);

    ListMemberDTO findMemberById(long id);

    MemberEntity updateMember(ListMemberDTO user);

    List<ListMemberDTO> findMember(int findType, String findKeyword);

    // 로그인 처리 관련
    ListMemberDTO loginCheck(LoginRequestDTO tmpUser);
}
