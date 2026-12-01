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

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/appointment/new")
    public String showAppointmentForm(Model model) {
        model.addAttribute("pet",
                model.addAttribute("appointment",new Appointment()));

        return "appointment-form";
    }

    @PostMapping("/appointment/new")
    public String saveAppointment(@ModelAttribute("appointment") Appointment appointment, final Model model) {
        appointment.setAptStatus(AptStatus.PENDING);
        appointment = this.appointmentRepository.save(appointment);
        System.out.println(appointment.toString());
        model.addAttribute("appointment",appointment);

        return "redirect:/?success";
    }
}