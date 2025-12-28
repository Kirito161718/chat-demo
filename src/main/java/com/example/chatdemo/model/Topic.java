package com.example.chatdemo.model;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Topic {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);
    private int id;
    private String title;
    private String content;
    private String author;
    private Date createTime;
    private List<Reply> replies;

    public Topic(String title, String content, String author) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.title = title;
        this.content = content;
        this.author = author;
        this.createTime = new Date();
        this.replies = new ArrayList<>();
    }
    public void addReply(Reply reply) { this.replies.add(reply); }
    // Getters... 必须要有 Getter 方法，Thymeleaf 才能读取属性
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public Date getCreateTime() { return createTime; }
    public List<Reply> getReplies() { return replies; }
}