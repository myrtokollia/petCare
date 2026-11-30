package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private final UserRepository userRepository;

    public RegisterController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        if (userRepository.existsByEmailAddressIgnoreCase(user.getEmailAddress())) {
            model.addAttribute("errorMessage", "An account with this email already exists.");
            return "register";
        }

        if (userRepository.existsByMobilePhoneNumber(user.getMobilePhoneNumber())) {
            model.addAttribute("errorMessage", "An account with this mobile phone number already exists.");
            return "register";
        }

        System.out.println(user.toString());
        user = this.userRepository.save(user);
        System.out.println(user.toString());
        userRepository.save(user);
        return "redirect:/login";
    }
}