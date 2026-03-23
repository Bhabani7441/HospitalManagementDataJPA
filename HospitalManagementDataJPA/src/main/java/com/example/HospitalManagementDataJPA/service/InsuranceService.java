package com.example.HospitalManagementDataJPA.service;

import com.example.HospitalManagementDataJPA.entity.Insurance;
import com.example.HospitalManagementDataJPA.entity.Patient;
import com.example.HospitalManagementDataJPA.repository.InsuranceRepository;
import com.example.HospitalManagementDataJPA.repository.PatientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional // Ensure that method run in a DB transaction
    public Patient assignInsuranceToPatient(Insurance insurance , Long patientId){
        Patient patient = patientRepository.findById(patientId)      // create this in the persistence context Transactional annotation
                .orElseThrow(() -> new RuntimeException("Invalid Id"));

        patient.setInsurance(insurance); // Now patient has been dirtied

        insurance.setPatient(patient); // To maintained bidirectional consistency // Patient -> Owning side

        return patient;
    }

    @Transactional
    public Patient disassocaiatedInsuranceFromPatient ( Long patientId ) {
        Patient patient = patientRepository.findById(patientId)      // create this in the persistence context Transactional annotation
                .orElseThrow(() -> new RuntimeException("Invalid Id"));

        patient.setInsurance(null);
        return patient;
    }
}
