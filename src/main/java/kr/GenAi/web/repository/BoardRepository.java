package kr.GenAi.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kr.GenAi.web.entity.Board;

// 유저가 게시글 전체조회 요청 -> Controller -> Service -> Repository -> Hibernate -> DB 접속
// Mapper 와 같은 역할 
@Repository
public interface BoardRepository extends JpaRepository<Board, Long>{

}
