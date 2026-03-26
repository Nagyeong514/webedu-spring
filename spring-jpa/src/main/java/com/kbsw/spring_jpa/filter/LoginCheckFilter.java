package com.kbsw.spring_jpa.filter;

import com.kbsw.user.dto.ListMemberDTO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
//필터 등록 설정 필요 ==> FilterConfig 클래스에서
//사전 처리 또는 사후 처리 구현==> Filter, Interceptor
@WebFilter(urlPatterns = {"/auth/*","/admin/*","/user/*"})
public class LoginCheckFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest)request;
        HttpSession session=req.getSession();
        ListMemberDTO loginUser=(ListMemberDTO)session.getAttribute("loginUser");
        if(loginUser==null){
            request.setAttribute("errorMsg","로그인을 해야 이용 가능합니다");
            throw new IllegalArgumentException("로그인을 해야 이용 가능합니다");
        }
        //로그인 했다면 다음 필터로 넘긴다
        chain.doFilter(request,response);

    }
}
