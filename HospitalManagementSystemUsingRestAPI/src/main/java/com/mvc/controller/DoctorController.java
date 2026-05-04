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
import com.mvc.service.DoctorService;
@RestController
@RequestMapping("/doctors")
public class DoctorController {
   private DoctorService service;
   public DoctorController(DoctorService service) {
	super();
	this.service = service;
   }  
   @PostMapping
   public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor){
	   Doctor obj = service.saveDoctor(doctor);
	   if(obj != null) {
		   return new ResponseEntity<>("Doctor added successfully.....", HttpStatus.OK);
	   }else {
		   return new ResponseEntity<>("Error in adding doctor details.....", HttpStatus.BAD_REQUEST);
	   }
   }
   @GetMapping("{id}")
	public ResponseEntity<?> searchDoctor(@PathVariable int id ){
		Doctor obj=service.searchDoctor(id);
		
		if(obj.getId() !=0) {
			return new ResponseEntity<>(obj,HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("Doctor not found ",HttpStatus.NOT_FOUND);
		}
	}
   @GetMapping
	public ResponseEntity<?> getAllDoctors(){
		List<Doctor> dctrList=service.getAllDoctors();
		if(dctrList.size() >0) {
			return new ResponseEntity<>(dctrList, HttpStatus.FOUND);
		}
		else {
			return new ResponseEntity<>("Doctors Not Found", HttpStatus.NOT_FOUND);
		}
		
	}
   @PutMapping
	public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor){
		   Doctor obj= service.searchDoctor(doctor.getId());
		   
		   if(obj.getId() == null) {
			   return new ResponseEntity<> ("Invalid doctor Id", HttpStatus.BAD_REQUEST);
		   }
		   else {
			   service.saveDoctor(doctor);
			   return new ResponseEntity<> ("Doctor updated ", HttpStatus.OK);
		   }
	}
   @DeleteMapping("{id}")
	public ResponseEntity<?>  deleteDoctor(@PathVariable Integer id){
	   Doctor obj= service.searchDoctor(id);
		   
		   if(obj.getId() == null) {
			   return new ResponseEntity<> ("Invalid doctors Id", HttpStatus.BAD_REQUEST);
		   }
		   else {
			   service.deleteDoctor(id);
			   return new ResponseEntity<> ("Doctor deleted ", HttpStatus.OK);
		   }
	}
}
