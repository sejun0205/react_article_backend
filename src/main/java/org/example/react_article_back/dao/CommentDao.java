package org.example.react_article_back.dao;

import org.example.react_article_back.dto.CommentDto;
import org.example.react_article_back.dto.CommentListDto;
import org.example.react_article_back.dto.CommentUpdateRequestDto;

import java.util.List;

public interface CommentDao {
    int insertComment(CommentDto commentDto);
    List<CommentListDto> selectCommentsByBoard(int boardBno);
    int updateComment(CommentUpdateRequestDto commentUpdateRequestDto);
    int deleteComment (int commentBno, int userBno);
}
