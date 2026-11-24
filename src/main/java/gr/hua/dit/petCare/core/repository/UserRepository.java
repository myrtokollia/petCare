package gr.hua.dit.petCare.core.repository;

import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.model.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findAllByType(UserType type);

    Optional<User> findFirstByOrderByCreatedAtDesc();

    Optional<User> findByEmailAddressIgnoreCase(final String emailAddress);

    boolean existsByEmailAddressIgnoreCase(final String emailAddress);

    boolean existsByMobilePhoneNumber(final String mobilePhoneNumber);

    boolean existsByIdIgnoreCase(final String id);
}