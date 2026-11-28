package gr.hua.dit.petCare.core.repository;

import gr.hua.dit.petCare.core.model.Appointment;
import gr.hua.dit.petCare.core.model.Pet;
import gr.hua.dit.petCare.core.model.User;
import gr.hua.dit.petCare.core.model.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByOwnerId(Long ownerId);
    List<Appointment> findByPet_PetId(Long petId);

}
