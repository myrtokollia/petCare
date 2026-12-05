package gr.hua.dit.petCare.core.service;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.service.model.UserRegistrationRequest;
import gr.hua.dit.petCare.core.service.model.UserView;

import java.util.List;

public interface UserRegistationService {
    List<User> getusers();
    UserView userRegistation(UserRegistrationRequest registrationRequest);
}
