package gr.hua.dit.petCare.core.service.mapper;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.service.model.UserView;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserView convertUserToUserView(final User user) {
        if (user== null) {
            return null;
        }
        final UserView userView = new UserView(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getMobilePhoneNumber(),
                user.getEmailAddress(),
                user.getType()
        );
        return userView;
    }
}
