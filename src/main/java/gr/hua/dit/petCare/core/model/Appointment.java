package gr.hua.dit.petCare.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;


@Entity
@Table(
        name = "appointment",
        /*       uniqueConstraints = {
                      @UniqueConstraint(name = "uk_person_hua_id", columnNames = "hua_id"),
                       @UniqueConstraint(name = "uk_date", columnNames = "date"),
                       @UniqueConstraint(name = "uk_time", columnNames = "time"),
                       @UniqueConstraint(name = "purpose", columnNames = "purpose"),
                       @UniqueConstraint(name = "uk_person_mobile_phone_number", columnNames = "mobile_phone_number")
               }*/
        indexes = {
                @Index(name ="apt_status", columnList = "aptStatus"),
                @Index(name = "apt_id", columnList = "apt_id")
        }
)
public class Appointment {


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "apt_id")
    private Long aptId;

    @Column(name = "purpose", nullable = false, length = 100)
    private String purpose;//

    @Column(name = "message", nullable = false, length = 100)
    private String message;

    @Column(name = "apt_status", nullable = false, length = 100)
    private AptStatus aptStatus;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "apt_date", nullable = false)
    private LocalDateTime aptDate;

    //@ManyToOne(fetch = FetchType.LAZY, optional = true)
    //@JoinColumn(name = "owner_id", nullable = true, foreignKey = @ForeignKey(name = "fk_appointment_owner"))
    //private User owner;

    //ΝΑ ΤΟ ΑΛΛΑΞΟΥΜΕ!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(referencedColumnName = "pet_id", nullable = true, foreignKey = @ForeignKey(name = "fk_pet_apt"))
    private Pet pet;

    public Appointment() {
    }

    public Appointment(Pet pet,
                       Long aptId,
                       String purpose,
                       AptStatus aptStatus,
                       String message,
                       LocalDateTime aptDate,
                       Instant createdAt) {
        this.aptId = aptId;
        this.purpose = purpose;
        this.aptStatus = aptStatus;
        this.message = message;
        this.createdAt = createdAt;
        this.aptDate = aptDate;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public Long getId() {
        return aptId;
    }

    public void setId(Long id) {
        this.aptId = aptId;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Pet getPet() {
        return pet;
    }

    public AptStatus getAptStatus() {
        return aptStatus;
    }

    public void setAptStatus(AptStatus aptStatus) {
        this.aptStatus = aptStatus;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getAptDate() {
        return aptDate;
    }

    public void setAptDate(LocalDateTime aptDate) {
        this.aptDate = aptDate;
    }

    @Override
    public String toString() {
        return "Appointment{"+
                "id=" + aptId+
                ",status=" + aptStatus +
                ",apt date=" + aptDate +
                ",apt purpose=" + purpose +
                ",apt message=" + message +

                '}';
    }
}





