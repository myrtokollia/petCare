package gr.hua.dit.petCare.web.ui;

import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomePageController {

    @GetMapping("/")
    public String showHomepage(/*final Authentication authentication*/) {
     /*   if (AuthUtils.isAuthenticated(authentication)) {
            return "redirect:/profile";
        } */
        return "homepage";
    }
    @GetMapping("/login")
    public String showLoginForm(){
        return "login";
    }

    @PostMapping("/login")
    public String login() {
        return "redirect:/mainpage";


    }}

