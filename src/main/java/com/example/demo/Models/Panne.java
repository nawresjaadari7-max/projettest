package com.example.demo.Models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Panne {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
    private String titre;
    private String description;
    private String status;
    private String datedecreation;
    
    @JsonIgnore
    @OneToMany(mappedBy = "panne", cascade = CascadeType.ALL)
    private List<Solution> solutions;
    
    
    //getter&setter
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getDatedecreation() {
		return datedecreation;
	}
	public void setDatedecreation(String datedecreation) {
		this.datedecreation = datedecreation;
	}
    
    
}
