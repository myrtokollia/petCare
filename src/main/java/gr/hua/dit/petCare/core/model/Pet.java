package gr.hua.dit.petCare.core.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(
        name = "pet",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_pet_id", columnNames = "pet_id"),
                @UniqueConstraint(name = "uk_owner_email_address", columnNames = "owner_email_address"),
                @UniqueConstraint(name = "uk_owner_mobile_phone_number", columnNames = "owner_mobile_phone_number")
        },
        indexes = {
                @Index(name = "idx_pet_type", columnList = "type"),
                @Index(name = "idx_pet_last_name", columnList = "pet_last_name")
        }
)

public class Pet {
   /* public String pName;
    public String pType;
    public String pGender;
    public String pAge;
    public String pWeight;*/
   @Id
   @GeneratedValue(strategy = GenerationType.SEQUENCE)
   @Column(name = "id")
   private Long id;

    @Column(name = "pet_id", nullable = false, length = 20)
    private String petId;

    @Column(name = "pet_name", nullable = false, length = 100)
    private String petName;

    @Column(name = "pet_last_name", nullable = false, length = 100)
    private String petLastName;

    @Column(name = "owner_mobile_phone_number", nullable = false, length = 18)
    private String ownerMobilePhoneNumber; // E164

    @Column(name = "owner_email_address", nullable = false, length = 100)
    private String ownerEmailAddress;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 20)
    private UserType type;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public Pet() {
    }

    public Pet(Long id,
                  String petId,
                  String petName,
                  String petLastName,
                  String ownerMobilePhoneNumber,
                  String ownerEmailAddress,
                  UserType type,
                  String passwordHash,
                  Instant createdAt) {
        this.id = id;
        this.petId = petId;
        this.petName = petName;
        this.petLastName = petLastName;
        this.ownerMobilePhoneNumber = ownerMobilePhoneNumber;
        this.ownerEmailAddress = ownerEmailAddress;
        this.type = type;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String huaId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String firstName) {
        this.petName = petName;
    }

    public String getPetLastName() {
        return petLastName;
    }

    public void setPetLastName(String petLastName) {
        this.petLastName = petLastName;
    }

    public String getOwnerMobilePhoneNumber() {
        return ownerMobilePhoneNumber;
    }

    public void setOwnerMobilePhoneNumber(String ownerMobilePhoneNumber) {
        this.ownerMobilePhoneNumber = ownerMobilePhoneNumber;
    }

    public String getOwnerEmailAddress() {
        return ownerEmailAddress;
    }

    public void setOwnerEmailAddress(String ownerEmailAddress) {
        this.ownerEmailAddress = ownerEmailAddress;
    }

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Pet{" +
                "id=" + id +
                ", petId='" + petId + '\'' +
                ", type=" + type +
                '}';
    }


}
