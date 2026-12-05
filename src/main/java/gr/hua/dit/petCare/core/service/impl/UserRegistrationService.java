package gr.hua.dit.petCare.core.service.impl;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.repository.UserRepository;
import gr.hua.dit.petCare.core.service.UserRegistationService;
import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserView;
import gr.hua.dit.petCare.core.model.UserType;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public final class UserRegistrationService implements UserRegistationService {

    private final UserRepository userRepository;


    public UserRegistrationService(final UserRepository userRepository){
        if (userRepository == null) throw new NullPointerException();
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getusers() {
        return List.of();
    }

    @Override
    public UserView userRegistation(final UserRegistrationRequest registrationRequest) {
        if (registrationRequest == null) throw new NullPointerException();
        final UserType type = registrationRequest.type();
        final String firstName = registrationRequest.firstName();
        final String lastName = registrationRequest.lastName();
        final String emailAddress = registrationRequest.emailAddress();
        final String mobilePhoneNumber = registrationRequest.mobilePhoneNumber();
        final String rawPassword = registrationRequest.rawPassword();

        User user = new User();
        user.setId(null);
        user.setType(type);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmailAddress(emailAddress);
        user.setMobilePhoneNumber(mobilePhoneNumber);
        user.setPasswordHash(rawPassword);
        user.setCreatedAt(null);

        user = this.userRepository.save(user);

        final UserView userView = null;

        return userView;
    }
}
