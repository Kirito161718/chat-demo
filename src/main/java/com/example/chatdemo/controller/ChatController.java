package com.example.chatdemo.controller;


import com.example.chatdemo.model.Reply;
import com.example.chatdemo.model.Topic;
import com.example.chatdemo.model.User;
import com.example.chatdemo.repository.DataRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private DataRepository dataRepository;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("topicList", dataRepository.findAllTopics());
        return "list"; // 对应 templates/list.html
    }

    @GetMapping("/add")
    public String addPage() {
        return "add"; // 对应 templates/add.html
    }

    @PostMapping("/add")
    public String doAdd(@RequestParam String title, @RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        dataRepository.addTopic(new Topic(title, content, user.getUsername()));
        return "redirect:/chat/list";
    }

    @GetMapping("/detail")
    public String detail(@RequestParam int id, Model model) {
        Topic topic = dataRepository.findTopicById(id);
        if (topic == null) return "redirect:/chat/list";
        model.addAttribute("topic", topic);
        return "detail"; // 对应 templates/detail.html
    }

    @PostMapping("/reply")
    public String reply(@RequestParam int topicId, @RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        Topic topic = dataRepository.findTopicById(topicId);
        if (topic != null) {
            topic.addReply(new Reply(content, user.getUsername()));
            return "redirect:/chat/detail?id=" + topicId;
        }
        return "redirect:/chat/list";
    }
}