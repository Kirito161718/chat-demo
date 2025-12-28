package com.example.chatdemo.controller;


import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

@Controller
public class CaptchaController {

    @GetMapping("/captcha")
    public void getCaptcha(HttpSession session, HttpServletResponse resp) throws IOException {
        resp.setContentType("image/jpeg");
        resp.setHeader("Pragma", "No-cache");
        resp.setHeader("Cache-Control", "no-cache");
        resp.setDateHeader("Expires", 0);

        int width = 100, height = 38;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        g.setColor(new Color(240, 240, 240));
        g.fillRect(0, 0, width, height);
        g.setFont(new Font("Segoe UI", Font.BOLD, 22));

        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            String r = String.valueOf(random.nextInt(10));
            sb.append(r);
            g.setColor(new Color(random.nextInt(100), random.nextInt(100), random.nextInt(100)));
            g.drawString(r, 20 * i + 10, 28);
        }

        // 存入 Session 用于校验
        session.setAttribute("SESSION_CODE", sb.toString());
        g.dispose();
        ImageIO.write(image, "JPEG", resp.getOutputStream());
    }
}