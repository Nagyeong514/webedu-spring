package com.kbsw.spring_jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Autowired
    private UserDetailsService userDetailService;

    private static final String[] WHITE_LIST={"/", "/index.html", "/api/users",  "/login","/signup","/public/**"};

    @Bean
    public WebSecurityCustomizer configure(){
        //보안 필터 체인을 거치지 않을 url패턴을 지정 (정적인 파일들)
        return (web->web.ignoring().requestMatchers("/static/**"));
    }
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.csrf(csrf-> csrf.disable())
                .authorizeHttpRequests(auth->auth.requestMatchers(WHITE_LIST)
                .permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN") //관리자 전용
                .requestMatchers(HttpMethod.GET,"/api/users").hasRole("ADMIN")//관리자 허용
                .requestMatchers("/auth/**").hasAnyRole("USER","ADMIN")//회원,관리자 허용
                .anyRequest().authenticated())//위 url패턴을 제외한 요청에 대해서는 인증을 거치도록
                .formLogin(form->form.loginPage("/login").defaultSuccessUrl("/"))
                .logout(logout->logout.logoutSuccessUrl("/").invalidateHttpSession(true))
                .exceptionHandling(exception
                        ->exception.accessDeniedPage("/accessDenied"));//컨트롤러 매핑 필요함

        return http.build();
    }

    //인증 관리자 설정
    @Bean
    public AuthenticationManager authenticationManager(
            HttpSecurity http,BCryptPasswordEncoder passwordEncoder)
            throws Exception
    {
        DaoAuthenticationProvider authProvider
                =new DaoAuthenticationProvider();
        //DaoAuthenticationProvider 는 UserDetailsService 를사용하여
        //사용자 정보를 DB에서 가져와 인증 처리하는 객체
        authProvider.setUserDetailsService(userDetailService);
        //UserDetailsService는 사용자 정보를 가져오는 역할을 하는 객체
        //이메일로 사용자 정보를 DB에서 조회하는 로직을 처리하고
        //AuthenticationManager는 이를 바탕으로 인증을 진행한다
        //만약 회원이 아니라면 AuthenticationManager는 AuthenticationException
        //을 발생시킨다.==> 예외는 ExceptionTranslationFilter에서
        //처리되어 로그인 실패시 리다이렉트시키거나 메시지를 발생시킨다
        authProvider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(authProvider);
    }

}
