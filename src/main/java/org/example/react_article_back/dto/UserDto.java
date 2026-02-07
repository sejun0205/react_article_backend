package org.example.react_article_back.dto;

import java.util.Date;

public class UserDto {
    private int userBno;
    private String userId;
    private String userPwd;
    private Date createdAt;

    public int getUserBno() {
        return userBno;
    }

    public void setUserBno(int userBno) {
        this.userBno = userBno;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserPwd() {
        return userPwd;
    }

    public void setUserPwd(String userPwd) {
        this.userPwd = userPwd;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
