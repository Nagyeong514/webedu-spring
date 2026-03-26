package com.kbsw.user.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

//private < 생략형 < protected <public
@NoArgsConstructor(access = AccessLevel.PROTECTED) //외부에서 기본생성자로 생성 불가
@AllArgsConstructor
@Builder //Builder pattern을 이용해서 객체 생성 (매개변수 생성자 필수)
@Setter
@Getter
@ToString
@Entity
@Table(name="spring_security_user") //테이블명 (spring_user) 기술
@EntityListeners(AuditingEntityListener.class) // 날짜 자동 생성
public class MemberEntity implements UserDetails {
    /*Spring Security에서 사용자 인증 및 권한 관리를 하려면, 사용자 정보를 담는 객체가 필요하다.
    Spring Security는 이를 위해 UserDetails 인터페이스를 제공하며, 이 인터페이스를 구현해야 함
    UserDetailsService에서 loadUserByUsername() 메서드를 호출할 때,
    반환되는 객체는 반드시 UserDetails 타입이어야 함.
   우리가 만든 MemberEntity가 UserDetails를 구현하지 않으면,
   Spring Security는 이를 사용자 정보로 인식하지 못함.
    */

    @Id //PK에 붙인다
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="email", nullable = false)
    private String email;

    @Column(name="passwd", nullable = false)
    private String passwd;
    
    private String role; //회원 권한 (USER, ADMIN)

    @CreatedDate //생성 날짜를 자동으로 주입 (설정이 필요함 => @EntityListeners
                //@EnableJpaAuditing(SpringJpaApplication에서)
    private LocalDateTime indate; //회원 가입한 날짜

    @LastModifiedDate //마지막 수정날짜를 자동으로 주입
    @Column(name="updated_at")
    private LocalDateTime updatedAt;//회원정보 수정한 날짜


    //사용자의 권한(role)을 반환하는 메서드
    /*Spring Security는 getAuthorities()를 통해 권한을 확인하는데,
    이를 구현하지 않으면 ROLE_USER, ROLE_ADMIN 같은 역할을 설정할 수 없음.*/
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //DB에 저장하는 값은 ADMIN, USER ==>SECURITY에서는 앞에 "ROLE_"접두어를
        //붙여 반환해야 함.
        List arr=List.of(new SimpleGrantedAuthority("ROLE_"+this.role));
        //USER=> ROLE_USER, ADMIN=>ROLE_ADMIN
        return arr;
    }

    @Override //사용자 비밀번호 반환
    public String getPassword() {
        return this.passwd;
    }

    @Override //id, email 등 unique한 필드를 반환
    public String getUsername() {
        return this.email;
    }

    @Override//계정 만료 여부
    public boolean isAccountNonExpired() {
        return true;//=> 만료되지 않았단 의미.
    }

    //계정 잠금 여부 반환
    @Override
    public boolean isAccountNonLocked() {
        return true;//=> 잠금되지 않음
    }

    //패스워드 만료 여부 반환
    @Override
    public boolean isCredentialsNonExpired() {
        return true;//만료되지 않음
    }
    //계정 사용 가능 여부 반환
    @Override
    public boolean isEnabled() {
        return true;//=> 사용 가능
    }


}
