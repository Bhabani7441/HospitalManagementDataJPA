package com.example.HospitalManagementDataJPA.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Fetch;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@Table(
         name = "Patient_tbl", // for renaming the entity table
        uniqueConstraints = {
              /*  @UniqueConstraint(
                        name = "unique_patient_email",
                        columnNames = {"email"}
                ), */
                @UniqueConstraint(
                        name = "unique_name_birthdate",
                        columnNames = {"name", "birthDate"}
                )
        },
        indexes = {
                @Index( name = "index_patient_birthdate" , columnList = "birthDate")
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "birthDate")
    private LocalDate birthDate;

    @Column(unique = true , nullable = false)
    private String email;

    private String gender;

    @OneToOne(cascade = {CascadeType.ALL} ,orphanRemoval = true)
    @JoinColumn(name = "patient_insurance_id")  // for renaming the join column
    private Insurance insurance;                // Owning side

    @OneToMany(mappedBy = "patient" , cascade = {CascadeType.REMOVE} , orphanRemoval = true , fetch = FetchType.EAGER) // orphanRemoval -> if child is existed without parents then it delete the child also
    private List<Appointment> appointments = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "doctor_Id")
    @ToString.Exclude
    private Doctor doctor;
}