package com.example.chatdemo.controller;


import com.example.chatdemo.model.User;
import com.example.chatdemo.repository.DataRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private DataRepository dataRepository;

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login"; // 自动寻找 templates/login.html
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String code,
                          HttpSession session,
                          Model model) {

        String sessionCode = (String) session.getAttribute("SESSION_CODE");
        session.removeAttribute("SESSION_CODE");

        if (sessionCode == null || !sessionCode.equalsIgnoreCase(code)) {
            model.addAttribute("msg", "验证码错误");
            return "login";
        }

        User user = dataRepository.findUser(username);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("currentUser", user);
            return "redirect:/chat/list";
        }

        model.addAttribute("msg", "用户名或密码错误");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}