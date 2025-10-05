package vn.iostar.springsecurity.web;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/")
    public String index(Authentication auth, Model model) {
        model.addAttribute("name", auth != null ? auth.getName() : "guest");
        return "index";
    }

    @GetMapping("/hello")
    public String hello() { return "hello"; }

    @GetMapping("/customer")
    public String customers() { return "customers"; }

    @GetMapping("/403")
    public String denied() { return "403"; }
}
