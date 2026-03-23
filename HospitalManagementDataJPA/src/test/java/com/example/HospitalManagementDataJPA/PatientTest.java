package com.example.HospitalManagementDataJPA;

import com.example.HospitalManagementDataJPA.entity.Patient;
import com.example.HospitalManagementDataJPA.repository.PatientRepository;
import com.example.HospitalManagementDataJPA.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void FetchPatient () {
        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.print(patientList);
    }
}
