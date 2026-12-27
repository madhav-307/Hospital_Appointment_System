package com.madhav.hospital.service;

import com.madhav.hospital.entity.Patient;
import com.madhav.hospital.exception.DuplicatePatientException;
import com.madhav.hospital.exception.ResourceNotFoundException;
import com.madhav.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository repository;
    public PatientService(PatientRepository repository) { this.repository = repository; }

    public Patient register(Patient patient) {
        if (repository.findByEmailIgnoreCase(patient.getEmail()).isPresent())
            throw new DuplicatePatientException("A patient is already registered with this email address.");
        return repository.save(patient);
    }
    public List<Patient> getAll() { return repository.findAll(); }
    public Patient getById(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Patient not found with ID: " + id));
    }
}
