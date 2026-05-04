package com.mvc.controller;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mvc.model.Doctor;
import com.mvc.model.Patient;
import com.mvc.service.PatientService;
@RestController
@RequestMapping("/patients")
public class PatientController {
   private PatientService service;

   public PatientController(PatientService service) {
	super();
	this.service = service;
   }
   @PostMapping
   public ResponseEntity<?> savePatient(@RequestBody Patient patient){
	   Patient obj = service.savePatient(patient);
	   if(obj != null) {
		   return new ResponseEntity<>("Patient added successfully...",HttpStatus.OK);
	   }else {
		   return new ResponseEntity<>("Error in adding patient details..",HttpStatus.BAD_REQUEST);
	   }
   }
   @GetMapping("{id}")
	public ResponseEntity<?> searchPatient(@PathVariable int id ){
	   Patient obj=service.searchPatient(id);
		
		if(obj.getId() !=0) {
			return new ResponseEntity<>(obj,HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("Patient not found ",HttpStatus.NOT_FOUND);
		}
	}
  @GetMapping
	public ResponseEntity<?> getAllPatients(){
		List<Patient> ptntList=service.getAllPatients();
		if(ptntList.size() >0) {
			return new ResponseEntity<>(ptntList, HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("Patients Not Found", HttpStatus.NOT_FOUND);
		}
		
	}
  @PutMapping
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient){
	  Patient obj= service.searchPatient(patient.getId());
		   
		   if(obj.getId() == null) {
			   return new ResponseEntity<> ("Invalid Patient Id", HttpStatus.BAD_REQUEST);
		   }
		   else {
			   service.savePatient(patient);
			   return new ResponseEntity<> ("Patient updated ", HttpStatus.OK);
		   }
	}
  @DeleteMapping("{id}")
	public ResponseEntity<?>  deletePatient(@PathVariable Integer id){
	  Patient obj= service.searchPatient(id);
		   
		   if(obj.getId() == null) {
			   return new ResponseEntity<> ("Invalid Patients Id", HttpStatus.BAD_REQUEST);
		   }
		   else {
			   service.deletePatient(id);
			   return new ResponseEntity<> ("Patient deleted ", HttpStatus.OK);
		   }
	}
   
}
