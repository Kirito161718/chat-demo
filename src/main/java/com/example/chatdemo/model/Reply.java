package com.example.chatdemo.model;

import java.util.Date;

public class Reply {
    private String content;
    private String author;
    private Date createTime;

    public Reply(String content, String author) {
        this.content = content;
        this.author = author;
        this.createTime = new Date();
    }
    // Getters
    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public Date getCreateTime() { return createTime; }
}