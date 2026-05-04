package com.mvc.service;
import java.util.List;

import org.springframework.stereotype.Service;
import com.mvc.model.Doctor;
import com.mvc.model.Patient;
import com.mvc.repository.PatientRepository;
@Service
public class PatientService {
     private PatientRepository repository;

	 public PatientService(PatientRepository repository) {
		super();
		this.repository = repository;
	 }

	 public Patient savePatient(Patient patient) {	
		return repository.save(patient);
	 }

	 public Patient searchPatient(int id) {
		 return repository.findById(id).orElse(new Patient());
	 }

	 public List<Patient> getAllPatients() {
		 return repository.findAll();
	 }

	 public void deletePatient(Integer id) {
		 repository.deleteById(id);		
	 }
}
