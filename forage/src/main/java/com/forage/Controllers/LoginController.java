package com.forage.Controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;
import com.forage.Models.UserModel;
import com.forage.Services.UserService;
@Controller
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String login() {
        return "login";
    }

    @PostMapping("/Login")
    public String authenticate(@RequestParam String username, @RequestParam String password, HttpSession session) {
        UserModel user = userService.authenticate(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/home";
        } else {
            return "redirect:/?error";
        }
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}