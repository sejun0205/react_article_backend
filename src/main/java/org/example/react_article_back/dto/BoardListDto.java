package org.example.react_article_back.dto;

import java.time.LocalDateTime;

public class BoardListDto {
    private int boardBno;
    private String boardTitle;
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
