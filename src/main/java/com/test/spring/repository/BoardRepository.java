package com.test.spring.repository;

import com.test.spring.domain.Board;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * author      : jwlee
 * date        : 2025-08-27
 * description :
 *
 */
public interface BoardRepository extends JpaRepository<Board, Integer> {

}
