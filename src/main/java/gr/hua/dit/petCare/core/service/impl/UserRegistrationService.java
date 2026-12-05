package gr.hua.dit.petCare.core.service.impl;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.repository.UserRepository;
import gr.hua.dit.petCare.core.service.mapper.UserMapper;
import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserRegistrationResult;
import gr.hua.dit.petCare.core.service.model.UserView;
import gr.hua.dit.petCare.core.model.UserType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public final class UserRegistrationService implements gr.hua.dit.petCare.core.service.UserRegistrationService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserRegistrationService(final PasswordEncoder passwordEncoder,final UserRepository userRepository, final UserMapper userMapper){
        if (userRepository == null) throw new NullPointerException();
        if (userMapper == null) throw new NullPointerException();
        if (passwordEncoder == null) throw new NullPointerException();
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserRegistrationResult userRegistation(final UserRegistrationRequest registrationRequest) {
        if (registrationRequest == null) throw new NullPointerException();
        final UserType type = registrationRequest.type();
        final String firstName = registrationRequest.firstName();
        final String lastName = registrationRequest.lastName();
        final String emailAddress = registrationRequest.emailAddress();
        final String mobilePhoneNumber = registrationRequest.mobilePhoneNumber();
        final String rawPassword = registrationRequest.rawPassword();

        /* ΕΔΩ ΜΠΑΙΝΟΥΝ ΠΑΡΑΜΕΤΡΟΙ
            if (!emailAddress.endsWith("@gmail.com")) {
            return UserRegistrationResult.fail("Not valid email");
        }*/
        final String hashedPassword = this.passwordEncoder.encode(rawPassword);
        User user = new User();
        user.setId(null);
        user.setType(type);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmailAddress(emailAddress);
        user.setMobilePhoneNumber(mobilePhoneNumber);
        user.setPasswordHash(hashedPassword);
        user.setCreatedAt(null);

        user = this.userRepository.save(user);

        final UserView userView = this.userMapper.convertUserToUserView(user);

        return UserRegistrationResult.success(userView);
    }
}