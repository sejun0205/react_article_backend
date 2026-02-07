package org.example.react_article_back.dto;

import java.sql.Timestamp;

public class CommentListDto {
    private int commentBno;
    private String commentContent;
    private String userId;
    private Timestamp createdAt;

    public int getCommentBno() {
        return commentBno;
    }

    public void setCommentBno(int commentBno) {
        this.commentBno = commentBno;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
