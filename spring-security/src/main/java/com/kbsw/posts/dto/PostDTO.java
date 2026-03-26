package com.kbsw.posts.dto;

import com.kbsw.posts.entity.Post;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostDTO {
    private Integer id;
    private String name;
    private String title;
    private String content;
    private String pwd;
    private String fileName;        // 저장된 파일명 (UUID 포함)
    private String originFileName;  // 원본 파일명
    private Integer fileSize;       // 파일 크기
    private Integer readNum;        // 조회수
    private LocalDateTime wdate;    // 작성일
    //엔티티 -> DTO변환
    public static PostDTO fromEntity(Post entity){
        return PostDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .title(entity.getTitle())
                .content(entity.getContent())
                .pwd(entity.getPwd())
                .fileName(entity.getFileName())
                .originFileName(entity.getOriginFileName())
                .fileSize(entity.getFileSize())
                .readNum(entity.getReadNum())
                .wdate(entity.getWdate())
                .build();
    }
    //DTO -> 엔티티로 변환
    public Post toEntity() {
        return Post.builder()
                .id(id)
                .name(name)
                .title(title)
                .content(content)
                .pwd(pwd)
                .fileName(fileName)
                .originFileName(originFileName)
                .fileSize(fileSize)
                .readNum(readNum != null ? readNum : 0)
                .wdate(wdate)
                .build();
    }

}
