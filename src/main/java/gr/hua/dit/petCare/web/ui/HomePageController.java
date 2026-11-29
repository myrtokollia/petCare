package gr.hua.dit.petCare.web.ui;

import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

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

}
