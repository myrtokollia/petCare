package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.Appointment;
import gr.hua.dit.petCare.core.model.AptStatus;
import gr.hua.dit.petCare.core.model.Pet;
import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.model.UserType;
import gr.hua.dit.petCare.core.repository.AppointmentRepository;
import gr.hua.dit.petCare.core.repository.PetRepository;
import gr.hua.dit.petCare.core.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final UserRepository userRepository;

    public AppointmentController(AppointmentRepository appointmentRepository,
                                 PetRepository petRepository,
                                 UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.petRepository = petRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/appointment/new")
    public String showAppointmentForm(Model model) {
        Appointment appointment = new Appointment();
        Pet pet = new Pet();
        pet.setOwner(new User());
        appointment.setPet(pet);

        model.addAttribute("appointment", appointment);
        return "appointment-form";
    }

    @PostMapping("/appointment/new")
    public String saveAppointment(@ModelAttribute("appointment") Appointment appointment) {
        Pet pet = appointment.getPet();
        User owner = pet.getOwner();

        // 1. Συμπλήρωση υποχρεωτικών πεδίων του User και αποθήκευση
        owner.setType(UserType.OWNER);
        owner.setPasswordHash("guest_user"); // Υποχρεωτικό στη βάση (nullable = false)
        User savedOwner = userRepository.save(owner);

        // 2. Συμπλήρωση υποχρεωτικών πεδίων του Pet και αποθήκευση
        pet.setOwner(savedOwner);
        pet.setPetLastName(savedOwner.getLastName()); // Παίρνει το επώνυμο του ιδιοκτήτη
        Pet savedPet = petRepository.save(pet);

        // 3. Σύνδεση με το Appointment και αποθήκευση
        appointment.setPet(savedPet);
        appointment.setAptStatus(AptStatus.PENDING);
        appointmentRepository.save(appointment);

        return "redirect:/?success";
    }
}