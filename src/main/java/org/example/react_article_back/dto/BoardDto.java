package org.example.react_article_back.dto;

import java.util.Date;

public class BoardDto {

    private int boardBno;
    private int userBno;
    private String boardTitle;
    private String boardContent;
    private Date createdAt;

    public int getBoardBno() {
        return boardBno;
    }

    public void setBoardBno(int boardBno) {
        this.boardBno = boardBno;
    }

    public int getUserBno() {
        return userBno;
    }

    public void setUserBno(int userBno) {
        this.userBno = userBno;
    }

    public String getBoardTitle() {
        return boardTitle;
    }

    public void setBoardTitle(String boardTitle) {
        this.boardTitle = boardTitle;
    }

    public String getBoardContent() {
        return boardContent;
    }

    public void setBoardContent(String boardContent) {
        this.boardContent = boardContent;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
