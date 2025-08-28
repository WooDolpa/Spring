package com.test.spring.controller;

import com.test.spring.dto.BoardDto;
import com.test.spring.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * author      : jwlee
 * date        : 2025-08-27
 * description :
 *
 */
@RestController
@RequestMapping(path = "/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<Void> saveBoard(@RequestBody BoardDto dto) {
        boardService.saveBoard(dto);
        return ResponseEntity.ok().build();
    }
}
