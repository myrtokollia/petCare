package gr.hua.dit.petCare.core.security;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ApplicationUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public ApplicationUserDetailsService(final UserRepository userRepository) {
        if (userRepository == null) throw new NullPointerException();
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {
        if (username == null) throw new NullPointerException();
        if (username.isBlank()) throw new IllegalArgumentException();
        final User user = this.userRepository
                .findByEmailAddressIgnoreCase(username)
                .orElse(null);
        if (user == null) {
            throw new UsernameNotFoundException("person with emailAddress" + username + " does not exist");
        }
        return new ApplicationUserDetails(
                user.getId(),
                user.getEmailAddress(),
                user.getPasswordHash(),
                user.getType()
        );
    }
}