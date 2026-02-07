package org.example.react_article_back.dto;

import java.time.LocalDateTime;

public class BoardDetailDto {
    private int boardBno;
    private String boardTitle;
    private String boardContent;
    private String userId;
    private LocalDateTime createdAt;

    public int getBoardBno() {
        return boardBno;
    }

    public void setBoardBno(int boardBno) {
        this.boardBno = boardBno;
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

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
