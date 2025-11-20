package com.gyojincompany.home;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // 로그인 버튼 있는 페이지
    }

    @GetMapping("/home")
    public String home(Model model, OAuth2AuthenticationToken authentication) {

        OAuth2User oAuth2User = authentication.getPrincipal();

        model.addAttribute("name", oAuth2User.getAttribute("name"));
        model.addAttribute("email", oAuth2User.getAttribute("email"));
        model.addAttribute("picture", oAuth2User.getAttribute("picture"));

        return "home";
    }
}

