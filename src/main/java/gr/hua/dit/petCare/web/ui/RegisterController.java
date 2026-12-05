package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.UserType;
import gr.hua.dit.petCare.core.service.UserRegistrationService;
import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserRegistrationResult;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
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
    public String showRegistrationForm(
            final Authentication authentication,
            final Model model
    ) {
        if (authentication != null && (authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken))) {
            return "redirect:/mainpage";
        }

        // Initial data for the form.
        final UserRegistrationRequest personRegistrationRequest = new UserRegistrationRequest(UserType.OWNER, "", "", "", "", "");
        model.addAttribute("registrationRequest", personRegistrationRequest);

        return "register";
    }

    @PostMapping
    public String registerUser(final Authentication authentication, @ModelAttribute("registrationRequest") UserRegistrationRequest registrationRequest, final Model model) {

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

        if (authentication != null && (authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken))) {
            return "redirect:/mainpage"; // already logged in.
        }

        if(registrationResult.created()){
            return "redirect:/login";
        }

        model.addAttribute("registrationRequest", registrationRequest);
        model.addAttribute("errorMessage",registrationResult.reason());

        return "register";
    }
}