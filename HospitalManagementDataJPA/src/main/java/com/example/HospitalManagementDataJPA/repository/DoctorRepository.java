package com.example.HospitalManagementDataJPA.repository;

import com.example.HospitalManagementDataJPA.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}