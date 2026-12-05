package gr.hua.dit.petCare.core.security;

import gr.hua.dit.petCare.core.model.UserType;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class ApplicationUserDetails implements UserDetails{

    private final long userId;
    private final String emailAddress;
    private final String passwordHash;
    private final UserType type;

    public ApplicationUserDetails(final long userId,
                                  final String emailAddress,
                                  final String passwordHash,
                                  final UserType type) {
        if (userId <= 0) throw new IllegalArgumentException();
        if (emailAddress == null) throw new NullPointerException();
        if (emailAddress.isBlank()) throw new IllegalArgumentException();
        if (passwordHash == null) throw new NullPointerException();
        if (passwordHash.isBlank()) throw new IllegalArgumentException();
        if (type == null) throw new NullPointerException();

        this.userId = userId;
        this.emailAddress = emailAddress;
        this.passwordHash = passwordHash;
        this.type = type;
    }
    public long userId() {
        return this.userId;
    }

    public UserType type() {
        return this.type;
    }

    public String EmailAddress(){ return this.emailAddress;}


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        final String role;
        if (this.type == UserType.OWNER) role = "ROLE_OWNER";
        else if (this.type == UserType.VET) role = "ROLE_VET";
        else throw new RuntimeException("Invalid type: " + this.type);
        return Collections.singletonList(new SimpleGrantedAuthority(role));
    }

    @Override
    public @Nullable String getPassword() {
        return this.passwordHash;
    }

    @Override
    public String getUsername() {
        return this.emailAddress;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
}
