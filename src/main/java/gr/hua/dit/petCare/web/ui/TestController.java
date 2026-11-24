package gr.hua.dit.petCare.web.ui;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.model.UserType;
import gr.hua.dit.petCare.core.repository.UserRepository;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.time.Instant;

@RestController
public class TestController {
    private final UserRepository userRepository;
    public TestController(UserRepository userRepository) {
        this.userRepository = userRepository;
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
        return user.toString();

    }

}
