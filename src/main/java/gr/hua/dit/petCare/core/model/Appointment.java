package gr.hua.dit.petCare.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import java.time.Instant;
import java.time.LocalDateTime;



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
                    @Index(name ="status", columnList = "status"),
                    @Index(name = "idx_person_last_name", columnList = "last_name")
            }
    )
    public class Appointment {


        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE)
        @Column(name = "id")
        private Long id;

  //      @Column(name = "date", nullable = false, length = 20)
    //    private LocalDateTime date = ;

        @Column(name = "purpose", nullable = false, length = 100)
        private String purpose;//

        @Column(name = "message", nullable = false, length = 100)
        private String message;

        @Column(name = "pet_name", nullable = false, length = 18)
        private String petName; // E164

        @Column(name = "first_name", nullable = false, length = 18)
        private String firstName;

        @Column(name = "last_name", nullable = false, length = 18)
        private String lastName;


        @Column(name = "email_address", nullable = false, length = 100)
        private String emailAddress;

        @Column(name = "apt_status", nullable = false, length = 100)
        private String aptStatus;

        @NotNull
        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "id", nullable = false, foreignKey = @ForeignKey(name = "fk_ticket_student"))
        private User owner;

        @NotNull
        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "id", nullable = false, foreignKey = @ForeignKey(name = "fk_ticket_student"))
        private User vet;

        @CreationTimestamp
        @Column(name = "created_at", nullable = false, updatable = false)
        private Instant createdAt;

        @CreationTimestamp
        @Column(name = "apt_date", nullable = false)
        private LocalDateTime aptDate;

        public Appointment() {
        }

        public Appointment(Long id,
                      String firstName,
                      String lastName,
                      String purpose,
                      String aptStatus,
                      String emailAddress,
                      String message,
                      String petName,
                      LocalDateTime aptDate,
                      Instant createdAt) {
            this.id = id;
            this.purpose = purpose;
            this.aptStatus = aptStatus;
            this.emailAddress = emailAddress;
            this.message = message;
            this.petName = petName;
            this.createdAt = createdAt;
            this.aptDate = aptDate;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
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

        public String getPetName() {
            return petName;
        }

        public void setPetName(String petName) {
            this.petName = petName;
        }

        public String getEmailAddress() {
            return emailAddress;
        }

        public void setEmailAddress(String emailAddress) {
            this.emailAddress = emailAddress;
        }

        public String getAptStatus() {
            return aptStatus;
        }

        public void setAptStatus(String aptStatus) {
            this.aptStatus = aptStatus;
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
                        "id=" + id +
                        ",status=" + aptStatus +
                        ",pet_name=" + petName +
                        ",apt date=" + aptDate +
                        ",apt purpose=" + purpose +
                        ",apt message=" + message +

                        '}';
            }
    }



