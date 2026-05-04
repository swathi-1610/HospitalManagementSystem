package com.mvc.model;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Doctor {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer id;
   private String name;
   private String gender;
   private Double salary;
   private String specialization;
   @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
   @JsonIgnore
   List<Patient> patients;
   public Doctor() {
	// TODO Auto-generated constructor stub
   }
   public Doctor(Integer id, String name, String gender, Double salary, String specialization, List<Patient> patients) {
	super();
	this.id = id;
	this.name = name;
	this.gender = gender;
	this.salary = salary;
	this.specialization = specialization;
	this.patients = patients;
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
   public Double getSalary() {
	return salary;
   }
   public void setSalary(Double salary) {
	this.salary = salary;
   }
   public String getSpecialization() {
	return specialization;
   }
   public void setSpecialization(String specialization) {
	this.specialization = specialization;
   }
   public List<Patient> getPatients() {
	return patients;
   }
   public void setPatients(List<Patient> patients) {
	this.patients = patients;
   }
   
}   