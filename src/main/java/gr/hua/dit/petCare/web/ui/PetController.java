package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.Pet;
import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.repository.PetRepository;
import gr.hua.dit.petCare.core.repository.UserRepository;
import gr.hua.dit.petCare.core.security.CurrentUser;
import gr.hua.dit.petCare.core.security.CurrentUserProvider;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PetController {

    private final CurrentUserProvider currentUserProvider;
    private final PetRepository petRepository;
    private final UserRepository userRepository;

    public PetController(PetRepository petRepository, CurrentUserProvider currentUserProvider, UserRepository userRepository) {
        if (petRepository == null) throw new NullPointerException();
        if (currentUserProvider == null) throw new NullPointerException();
        if (userRepository == null) throw new NullPointerException();
        this.petRepository = petRepository;
        this.currentUserProvider = currentUserProvider;
        this.userRepository = userRepository;
    }

    @GetMapping("/newpet")
    public String showRegistrationForm(final Model model) {

        model.addAttribute("pet",
                new Pet());

        return "newpet";
    }

    @PostMapping("/newpet")
    public String handleFormSubmission(@ModelAttribute("pet") Pet pet, final Model model) {
        CurrentUser currentUser = currentUserProvider.getCurrentUser().orElseThrow(() -> new IllegalStateException("Δεν υπάρχει συνδεδεμένος χρήστης"));

        User owner = userRepository.findById(currentUser.id()).orElseThrow(() -> new IllegalStateException("Δεν βρέθηκε ο χρήστης στη βάση"));
        pet.setOwner(owner);
        System.out.println(pet.toString());
        pet = this.petRepository.save(pet);
        System.out.println(pet.toString());
        model.addAttribute("pet", pet);
        return "newpet";
    }

}
