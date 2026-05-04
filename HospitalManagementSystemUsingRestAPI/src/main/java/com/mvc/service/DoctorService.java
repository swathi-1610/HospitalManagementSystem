package com.mvc.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.mvc.model.Doctor;
import com.mvc.repository.DoctorRepository;
@Service
public class DoctorService {
    private DoctorRepository repository;
    
	public DoctorService(DoctorRepository repository) {
		super();
		this.repository = repository;
	}

	public Doctor saveDoctor(Doctor doctor) {
		return repository.save(doctor);
	}
    
	public Doctor searchDoctor(int id) {
		return repository.findById(id).orElse(new Doctor());
	}

	public List<Doctor> getAllDoctors() {
		return repository.findAll();
	}

	public void deleteDoctor(Integer id) {
		repository.deleteById(id);		
	}
}
