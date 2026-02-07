package org.example.react_article_back.dto;

public class CommentUpdateRequestDto {
    private Integer commentBno;
    private Integer userBno;
    private String commentContent;

    public Integer getCommentBno() {
        return commentBno;
    }

    public void setCommentBno(Integer commentBno) {
        this.commentBno = commentBno;
    }

    public Integer getUserBno() {
        return userBno;
    }

    public void setUserBno(Integer userBno) {
        this.userBno = userBno;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }
}
