package gr.hua.dit.petCare.core.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;
import java.time.LocalDateTime;


    @Entity
    @Table(
            name = "appointment"
     /*       uniqueConstraints = {
                   @UniqueConstraint(name = "uk_person_hua_id", columnNames = "hua_id"),
                    @UniqueConstraint(name = "uk_date", columnNames = "date"),
                    @UniqueConstraint(name = "uk_time", columnNames = "time"),
                    @UniqueConstraint(name = "purpose", columnNames = "purpose"),
                    @UniqueConstraint(name = "uk_person_mobile_phone_number", columnNames = "mobile_phone_number")
            },
            indexes = {
                    @Index(name = "idx_person_type", columnList = "type"),
                    @Index(name = "idx_person_last_name", columnList = "last_name")
            } */
    )
    public class Appointment {


        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE)
        @Column(name = "id")
        private Long id;

        @Column(name = "date", nullable = false, length = 20)
        private LocalDateTime date = ;

        @Column(name = "purpose", nullable = false, length = 100)
        private String purpose;//jkjkjkjkjkjkjkjkjkjkjkjk

        @Column(name = "message", nullable = false, length = 100)
        private String message;

        @Column(name = "pet_name", nullable = false, length = 18)
        private String petName; // E164

        @Column(name = "email_address", nullable = false, length = 100)
        private String emailAddress;

        @Column(name = "apt_status", nullable = false, length = 100)
        private String aptStatus;

        @Column(name = "first_name", nullable = false, length = 100)
        private String firstName;

        @Column(name = "last_name", nullable = false, length = 100)
        private String lastName;



        public Appointment() {
        }

        public Appointment(Long id,
                      LocalDateTime date,
                      String firstName,
                      String lastName,
                      String purpose,
                      String aptStatus,
                      String emailAddress,
                      String message,
                      String petName,
                      Instant createdAt) {
            this.id = id;
            this.huaId = huaId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.mobilePhoneNumber = mobilePhoneNumber;
            this.emailAddress = emailAddress;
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

        public String getHuaId() {
            return huaId;
        }

        public void setHuaId(String huaId) {
            this.huaId = huaId;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getMobilePhoneNumber() {
            return mobilePhoneNumber;
        }

        public void setMobilePhoneNumber(String mobilePhoneNumber) {
            this.mobilePhoneNumber = mobilePhoneNumber;
        }

        public String getEmailAddress() {
            return emailAddress;
        }

        public void setEmailAddress(String emailAddress) {
            this.emailAddress = emailAddress;
        }

        public PersonType getType() {
            return type;
        }

        public void setType(PersonType type) {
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
            return "Person{" +
                    "id=" + id +
                    ", huaId='" + huaId + '\'' +
                    ", type=" + type +
                    '}';
        }
    }


}
