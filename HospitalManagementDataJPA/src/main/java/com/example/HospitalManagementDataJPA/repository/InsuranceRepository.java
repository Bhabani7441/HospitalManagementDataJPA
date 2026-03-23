package com.example.HospitalManagementDataJPA.repository;

import com.example.HospitalManagementDataJPA.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}