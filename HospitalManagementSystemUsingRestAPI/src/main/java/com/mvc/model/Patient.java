package com.mvc.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Patient {
	   @Id
	   @GeneratedValue(strategy = GenerationType.IDENTITY)
	   private Integer id;
	   private String name;
	   private String gender;
	   private Double weight;
	   private String disease;
	   @ManyToOne
	   @JoinColumn(name = "doctor_id")
	   private Doctor doctor;
	   public Patient() {
		// TODO Auto-generated constructor stub
	   }
	   public Patient(Integer id, String name, String gender, Double weight, String disease, Doctor doctor) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.weight = weight;
		this.disease = disease;
		this.doctor = doctor;
	   }
	   public Integer getId() {
		   return id;
	   }
	   public void setId(Integer id) {
		   this.id = id;
	   }
	   public String getName() {
		   return name;
	   }
	   public void setName(String name) {
		   this.name = name;
	   }
	   public String getGender() {
		   return gender;
	   }
	   public void setGender(String gender) {
		   this.gender = gender;
	   }
	   public Double getWeight() {
		   return weight;
	   }
	   public void setWeight(Double weight) {
		   this.weight = weight;
	   }
	   public String getDisease() {
		   return disease;
	   }
	   public void setDisease(String disease) {
		   this.disease = disease;
	   }
	   public Doctor getDoctor() {
		   return doctor;
	   }
	   public void setDoctor(Doctor doctor) {
		   this.doctor = doctor;
	   }
	   
}
