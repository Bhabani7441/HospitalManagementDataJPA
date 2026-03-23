package com.example.HospitalManagementDataJPA;

import com.example.HospitalManagementDataJPA.entity.Appointment;
import com.example.HospitalManagementDataJPA.entity.Insurance;
import com.example.HospitalManagementDataJPA.entity.Patient;
import com.example.HospitalManagementDataJPA.service.AppointmentService;
import com.example.HospitalManagementDataJPA.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC1233")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance , 1L);
        System.out.println(patient);

        Patient newPatient = insuranceService.disassocaiatedInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }

    @Test
    public void testCreateAppointment() {

        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 12, 1, 14, 0, 0)) // December
                .reason("General Checkup")
                .build();

        Appointment savedAppointment =
                appointmentService.createNewAppointment(appointment,3L ,1L);

        System.out.println(savedAppointment);






        Appointment updatedAppointment = appointmentService.reAssignTheAppointmentToAnotherDoctor(savedAppointment.getId(), 2L);
        System.out.println(updatedAppointment);
    }


}
