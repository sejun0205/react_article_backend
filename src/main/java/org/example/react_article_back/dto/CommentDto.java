package org.example.react_article_back.dto;

public class CommentDto {
    private Integer commentBno;
    private Integer userBno;
    private Integer boardBno;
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

    public Integer getBoardBno() {
        return boardBno;
    }

    public void setBoardBno(Integer boardBno) {
        this.boardBno = boardBno;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }
}
