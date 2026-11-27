package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.Pet;
import gr.hua.dit.petCare.core.repository.PetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PetController {

    private final PetRepository petRepository;

    public PetController(PetRepository petRepository){
        if(petRepository == null) throw new NullPointerException();
        this.petRepository = petRepository;
    }

    @GetMapping("/newpet")
    public String showRegistrationForm(final Model model) {

        model.addAttribute("pet",
                new Pet(null, "", "", 0, 0.0, null, null, null));

        return "newpet";
    }

    @PostMapping("/newpet")
    public String handleFormSubmission(@ModelAttribute("pet") Pet pet, final Model model) {
        System.out.println(pet.toString());
        pet = this.petRepository.save(pet);
        System.out.println(pet.toString());
        model.addAttribute("pet",pet);
        return "newpet";
    }

}
