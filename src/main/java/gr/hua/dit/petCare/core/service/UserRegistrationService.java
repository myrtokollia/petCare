package gr.hua.dit.petCare.core.service;


import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserRegistrationResult;

public interface UserRegistrationService {

    UserRegistrationResult userRegistation(UserRegistrationRequest registrationRequest);
}
