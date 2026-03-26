package com.kbsw.posts.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name="spring_posts")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 2000)
    private String content;

    @Column(nullable = false, length = 20)
    private String pwd;

    @Column(length = 100)
    private String fileName; // 물리적 파일명

    @Column(length = 100)
    private String originFileName; // 원본 파일명

    private Integer fileSize; // 파일 크기

    @Column(nullable = false)
    @Builder.Default
    private Integer readNum = 0; // 기본값 0

    @CreationTimestamp
    private LocalDateTime wdate; // 생성일 자동 설정


}
