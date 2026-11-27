package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.*;
import gr.hua.dit.petCare.core.repository.AppointmentRepository;
import gr.hua.dit.petCare.core.repository.PetRepository;
import gr.hua.dit.petCare.core.repository.UserRepository;
import org.springframework.context.support.ApplicationObjectSupport;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.time.Instant;
import java.time.LocalDateTime;

@RestController
public class TestController {
    private final UserRepository userRepository;
    private final PetRepository petRepository;
    private final AppointmentRepository aptRepository;
    public TestController(UserRepository userRepository, PetRepository petRepository,AppointmentRepository aptRepository) {
        this.userRepository = userRepository;
        this.petRepository = petRepository;
        this.aptRepository = aptRepository;
    }

    @GetMapping(value = "test", produces = MediaType.TEXT_PLAIN_VALUE)
    public String test(){
        User user = new User();
        user.setId(null);
        user.setFirstName("Name1");
        user.setLastName("LastName2");
        user.setEmailAddress("owner1@gmail.com");
        user.setMobilePhoneNumber("6986543281");
        user.setType(UserType.OWNER);
        user.setPasswordHash("<invalid>");
        user.setCreatedAt(Instant.now());

        user = this.userRepository.save(user);
        Pet pet= new Pet();
        pet.setOwner(user);
        pet.setPetId(null);
        pet.setPetName("Tade");
        pet.setPetLastName("Tade");
        pet.setAge(10);
        pet.setWeight(5.200);
        pet.setType(PetType.CAT);
        pet = this.petRepository.save(pet);

        Appointment apt = new Appointment();
        apt.setPet(pet);
        apt.setAptDate(LocalDateTime.now());
        apt.setId(null);
        apt.setPurpose("...");
        apt.setMessage("...");
        apt.setAptStatus(AptStatus.PENDING);
        apt.setCreatedAt(Instant.now());
        apt= this.aptRepository.save(apt);

        return user.toString() + pet.toString() + apt.toString();

    }

}


