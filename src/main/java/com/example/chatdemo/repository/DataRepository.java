package com.example.chatdemo.repository;


import com.example.chatdemo.model.Topic;
import com.example.chatdemo.model.User;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class DataRepository {
    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final List<Topic> topics = Collections.synchronizedList(new ArrayList<>());

    public DataRepository() {
        users.put("admin", new User("admin", "123"));
        topics.add(new Topic("Thymeleaf 演示", "这是使用 Spring Boot + Thymeleaf 重构的版本。", "admin"));
    }

    public User findUser(String username) { return users.get(username); }
    public List<Topic> findAllTopics() { return topics; }
    public Topic findTopicById(int id) { return topics.stream().filter(t -> t.getId() == id).findFirst().orElse(null); }
    public void addTopic(Topic topic) { topics.add(0, topic); }
}