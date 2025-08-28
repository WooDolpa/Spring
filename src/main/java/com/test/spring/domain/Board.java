package com.test.spring.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.domain.Persistable;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 *
 * author      : jwlee
 * date        : 2025-08-27
 * description :
 *
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "board")
@EntityListeners(AuditingEntityListener.class)
public class Board implements Persistable<String> {

    @Id
    private String borderId;

    @Column(name = "subject")
    @Comment("제목")
    private String subject;

    @Column(name = "contents")
    @Comment("내용")
    private String contents;

    @CreatedDate
    private LocalDateTime createdDate;

    @Builder
    public Board(String borderId, String subject, String contents) {
        this.borderId = borderId;
        this.subject = subject;
        this.contents = contents;
    }

    // Persistable 인터페이스의 getId() 메서드 재정의
    @Override
    public String getId() {
        return borderId;
    }

    // Persistable 인터페이스의 isNew() 메서드 재정의
    @Override
    public boolean isNew() {
        // createdAt 필드가 null이면 새로운 엔티티로 간주
        return createdDate == null;
    }
}
