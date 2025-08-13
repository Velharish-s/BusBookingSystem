package com.example.busBoking1.Source;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LogDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int LoginId;
    private String userName;
    private String password;
    private String email;
    public LogDetail(){}

    public LogDetail(int loginId, String userName, String password, String email) {
        LoginId = loginId;
        this.userName = userName;
        this.password = password;
        this.email = email;
    }

    public int getLoginId() {
        return LoginId;
    }

    public void setLoginId(int loginId) {
        LoginId = loginId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
