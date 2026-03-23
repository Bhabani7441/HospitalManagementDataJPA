package com.example.HospitalManagementDataJPA.service;

import com.example.HospitalManagementDataJPA.entity.Appointment;
import com.example.HospitalManagementDataJPA.entity.Doctor;
import com.example.HospitalManagementDataJPA.entity.Patient;
import com.example.HospitalManagementDataJPA.repository.AppointmentRepository;
import com.example.HospitalManagementDataJPA.repository.DoctorRepository;
import com.example.HospitalManagementDataJPA.repository.PatientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class AppointmentService {
    public final AppointmentRepository appointmentRepository;
    public final PatientRepository patientRepository;
    public final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment , Long doctorId , Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Invalid Doctor Id"));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Invalid Patient Id"));

        // Validation
        if (appointment.getId() != null) {
            throw new RuntimeException("New appointment should not already have an ID");
        }

        // Set relationships (OWNING SIDE)
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        // Maintain bidirectional consistency
        patient.getAppointments().add(appointment);

        // Save appointment
        return  appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignTheAppointmentToAnotherDoctor ( Long appointmentId , Long doctorId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); // this will automatically call the update now, because it is dirtied now
        doctor.getAppointments().add(appointment); // just for bidirectional consistency

        return appointment;
    }
}
