package org.example.react_article_back.service;

import org.example.react_article_back.dto.BoardDetailDto;
import org.example.react_article_back.dto.BoardDto;
import org.example.react_article_back.dto.BoardListDto;
import org.example.react_article_back.dto.BoardUpdateRequestDto;

import java.util.List;

public interface BoardService {
    int insertBoard(BoardDto boardDto);
    List<BoardListDto> selectBoardList();
    BoardDetailDto selectBoardDetail(int boardBno);
    int updateBoard(BoardUpdateRequestDto boardUpdateRequestDto);
    int deleteBoard(int boardBno, int userBno);
}
