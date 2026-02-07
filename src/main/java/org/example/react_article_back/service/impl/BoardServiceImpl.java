package org.example.react_article_back.service.impl;

import org.example.react_article_back.dao.BoardDao;
import org.example.react_article_back.dto.BoardDetailDto;
import org.example.react_article_back.dto.BoardDto;
import org.example.react_article_back.dto.BoardListDto;
import org.example.react_article_back.dto.BoardUpdateRequestDto;
import org.example.react_article_back.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardServiceImpl implements BoardService {
    @Autowired
    private BoardDao boardDao;

    @Override
    public int insertBoard(BoardDto boardDto) {
        return boardDao.insertBoard(boardDto);
    }

    @Override
    public List<BoardListDto> selectBoardList() {
        return boardDao.selectBoardList();
    }

    @Override
    public BoardDetailDto selectBoardDetail(int boardBno) {
        return boardDao.selectBoardDetail(boardBno);
    }

    @Override
    public int updateBoard(BoardUpdateRequestDto boardUpdateRequestDto) {
        return boardDao.updateBoard(boardUpdateRequestDto);
    }

    @Override
    public int deleteBoard(int boardBno, int userBno) {
        return boardDao.deleteBoard(boardBno, userBno);
    }
}
