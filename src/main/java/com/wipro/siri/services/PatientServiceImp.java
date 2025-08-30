package com.wipro.siri.services;

import com.wipro.siri.entities.Patient;
import com.wipro.siri.repo.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImp implements PatientService {

    private final PatientRepo patientRepo;

    @Autowired
    public PatientServiceImp(PatientRepo patientRepo) {
        this.patientRepo = patientRepo;
    }

    @Override
    public Patient savePatient(Patient patient) {
        return patientRepo.save(patient);
    }

    @Override
    public Optional<Patient> getPatientById(Long id) {
        return patientRepo.findById(id);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    @Override
    public void deletePatient(Long id) {
        patientRepo.deleteById(id);
    }
}
