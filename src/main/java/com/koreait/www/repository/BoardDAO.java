package com.koreait.www.repository;

import java.util.List;

import com.koreait.www.domain.BoardVO;

public interface BoardDAO {

	int insert(BoardVO board);

	List<BoardVO> getList();

	BoardVO getDetail(int bno);

}
