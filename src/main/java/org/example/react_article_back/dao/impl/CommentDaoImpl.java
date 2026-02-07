package org.example.react_article_back.dao.impl;

import org.apache.ibatis.session.SqlSession;
import org.example.react_article_back.dao.CommentDao;
import org.example.react_article_back.dto.CommentDto;
import org.example.react_article_back.dto.CommentListDto;
import org.example.react_article_back.dto.CommentUpdateRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CommentDaoImpl implements CommentDao {

    @Autowired
    private SqlSession sqlSession;

    @Override
    public int insertComment(CommentDto commentDto) {
        return sqlSession.insert("board.insertComment", commentDto);
    }

    @Override
    public List<CommentListDto> selectCommentsByBoard(int boardBno) {
        Map<String, Object> param = new HashMap<>();
        param.put("boardBno", boardBno);
        return sqlSession.selectList("board.selectCommentsByBoard",param);
    }

    @Override
    public int updateComment(CommentUpdateRequestDto commentUpdateRequestDto) {
        return sqlSession.update("board.updateComment", commentUpdateRequestDto);
    }

    @Override
    public int deleteComment(int commentBno, int userBno) {
        Map<String, Object> param = new HashMap<>();
        param.put("commentBno", commentBno);
        param.put("userBno", userBno);

        return sqlSession.delete("board.deleteComment", param);
    }
}
