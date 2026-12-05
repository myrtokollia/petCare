package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.UserType;
import gr.hua.dit.petCare.core.service.UserRegistrationService;
import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserRegistrationResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private final UserRegistrationService userRegistrationService;

    public RegisterController(UserRegistrationService userRegistrationService) {
        this.userRegistrationService = userRegistrationService;
    }

    @GetMapping
    public String showRegisterForm(Model model) {
        model.addAttribute("registrationRequest", new UserRegistrationRequest(UserType.OWNER,"","","","",""));
        return "register";
    }

    @PostMapping
    public String registerUser(@ModelAttribute("registrationRequest") UserRegistrationRequest registrationRequest, final Model model) {

        final UserRegistrationResult registrationResult = this.userRegistrationService.userRegistation(registrationRequest);

        /* ΝΑ ΜΠΟΥΝ ΣΤΟ SERVICE ΑΡΓΟΤΕΡΑ!!!!
        if (userRepository.existsByEmailAddressIgnoreCase(user.getEmailAddress())) {
            model.addAttribute("errorMessage", "An account with this email already exists.");
            return "register";
        }

        if (userRepository.existsByMobilePhoneNumber(user.getMobilePhoneNumber())) {
            model.addAttribute("errorMessage", "An account with this mobile phone number already exists.");
            return "register";
        }*/

        if(registrationResult.created()){
            return "redirect:/login";
        }
        model.addAttribute("createdUserRequest", registrationRequest);
        model.addAttribute("errorMessage",registrationResult.reason());
        return "register";
    }
}