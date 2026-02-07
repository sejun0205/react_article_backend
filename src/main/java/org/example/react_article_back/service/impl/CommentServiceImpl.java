package org.example.react_article_back.service.impl;

import org.example.react_article_back.dao.CommentDao;
import org.example.react_article_back.dto.CommentDto;
import org.example.react_article_back.dto.CommentListDto;
import org.example.react_article_back.dto.CommentUpdateRequestDto;
import org.example.react_article_back.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    private CommentDao commentDao;

    @Override
    public int insertComment(CommentDto commentDto) {
        return commentDao.insertComment(commentDto);
    }

    @Override
    public List<CommentListDto> selectCommentsByBoard(int boardBno) {
        return commentDao.selectCommentsByBoard(boardBno);
    }

    @Override
    public int updateComment(CommentUpdateRequestDto commentUpdateRequestDto) {
        return commentDao.updateComment(commentUpdateRequestDto);
    }

    @Override
    public int deleteComment(int commentBno, int userBno) {
        return commentDao.deleteComment(commentBno,userBno);
    }
}
