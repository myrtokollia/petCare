package gr.hua.dit.petCare.core.service.model;

import gr.hua.dit.petCare.core.model.UserType;

public record UserView (
    long id,
    String firstName,
    String lastName,
    String mobilePhoneNumber,
    String emailAddress,
    UserType type
){}
