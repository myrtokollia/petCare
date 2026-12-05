package gr.hua.dit.petCare.core.security;

import gr.hua.dit.petCare.core.model.UserType;

public record CurrentUser(long id, String emailAddress, UserType type) {}

