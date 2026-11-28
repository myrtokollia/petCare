package gr.hua.dit.petCare.core.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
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
import java.time.Instant;

import java.time.Instant;

@Entity
@Table(
        name = "pet",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_pet_id", columnNames = "pet_id"),
        },
        indexes = {
                @Index(name = "idx_pet_type", columnList = "type"),
                @Index(name = "idx_pet_last_name", columnList = "pet_last_name")
        }
)
//gamo
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "pet_name", nullable = false, length = 100)
    private String petName;

    @Column(name = "pet_last_name", nullable = false, length = 100)
    private String petLastName;

    @Column(name = "age", nullable = true, length = 3)
    private int age;

    @Column(name = "weight", nullable = true, length = 10)
    private double weight;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "user_id", nullable = true, foreignKey = @ForeignKey(name = "fk_pet_owner"))
    private User owner;

    @Column(name = "type", nullable = false, length = 20)
    private PetType type;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public Pet() {
    }

    public Pet(
            Long petId,
            String petName,
            String petLastName,
            int age,
            double weight,
            User owner,
            PetType type,
            Instant createdAt) {
        this.owner = owner;
        this.petId = petId;
        this.petName = petName;
        this.petLastName = petLastName;
        this.age = age;
        this.weight = weight;
        this.type = type;
        this.createdAt = createdAt;
    }


    public Long getPetId() {
        return petId;
    }

    public void setPetId(Long petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getPetLastName() {
        return petLastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPetLastName(String petLastName) {
        this.petLastName = petLastName;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public User getOwner() {
        return owner;
    }

    public PetType getType() {
        return type;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setType(PetType type) {
        this.type = type;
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
                ", petId='" + petId + '\'' +
                ", name=" + petName +
                ", lastname=" + petLastName +
                ", type=" + type +
                ", weight=" + weight +
                ", age=" + age +
                '}';
    }


}