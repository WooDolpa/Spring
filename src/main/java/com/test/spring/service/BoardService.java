package com.test.spring.service;

import com.test.spring.domain.Board;
import com.test.spring.dto.BoardDto;
import com.test.spring.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * author      : jwlee
 * date        : 2025-08-27
 * description :
 *
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardService {

    private final BoardRepository boardRepository;

    @Transactional
    public void saveBoard(BoardDto dto) {

        Board board = Board.builder()
                .borderId(dto.getBorderId())
                .subject(dto.getSubject())
                .contents(dto.getContents())
                .build();

        boardRepository.save(board);
    }
}
