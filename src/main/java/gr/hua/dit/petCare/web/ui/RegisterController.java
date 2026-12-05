package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.model.UserType;
import gr.hua.dit.petCare.core.repository.UserRepository;
import gr.hua.dit.petCare.core.service.UserRegistationService;
import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserView;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private final UserRegistationService  userRegistationService;

    public RegisterController(UserRegistationService userRegistationService) {
        this. userRegistationService =  userRegistationService;
    }

    @GetMapping
    public String showRegisterForm(Model model) {
        model.addAttribute("registrationRequest", new UserRegistrationRequest(UserType.OWNER,"","","","",""));
        return "register";
    }

    @PostMapping
    public String registerUser(@ModelAttribute("registrationRequest") UserRegistrationRequest registrationRequest, final Model model) {

        final UserView userview = this.userRegistationService.userRegistation(registrationRequest);

        /*if (userRepository.existsByEmailAddressIgnoreCase(user.getEmailAddress())) {
            model.addAttribute("errorMessage", "An account with this email already exists.");
            return "register";
        }

        if (userRepository.existsByMobilePhoneNumber(user.getMobilePhoneNumber())) {
            model.addAttribute("errorMessage", "An account with this mobile phone number already exists.");
            return "register";
        }*/

        return "redirect:/login";
    }
}