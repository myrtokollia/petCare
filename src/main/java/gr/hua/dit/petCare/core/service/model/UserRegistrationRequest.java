package gr.hua.dit.petCare.core.service.model;
import gr.hua.dit.petCare.core.model.UserType;


public record UserRegistrationRequest(
        UserType type,
        String firstName,
        String lastName,
        String emailAddress,
        String mobilePhoneNumber,
        String rawPassword
) {}
