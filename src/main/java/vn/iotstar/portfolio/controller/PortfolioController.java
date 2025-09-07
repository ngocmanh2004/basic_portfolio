package vn.iotstar.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PortfolioController {

    @GetMapping("/")
    public String viewPortfolio(Model model) {
        model.addAttribute("name", "Nguyễn Ngọc Mạnh");
        model.addAttribute("jobTitle", "Frontend Developer");
        model.addAttribute("aboutMe", "Xin chào! Đây là trang portfolio cơ bản của tôi.");
        return "portfolio";
    }
}