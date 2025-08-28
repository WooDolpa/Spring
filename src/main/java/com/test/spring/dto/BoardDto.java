package com.test.spring.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 *
 * author      : jwlee
 * date        : 2025-08-27
 * description :
 *
 */
@Getter
@NoArgsConstructor
public class BoardDto {

    private String borderId;
    private String subject;
    private String contents;
}
