package com.anfsanchezcu.consumer.Entity;

import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "characters")
public class CharacterD {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;
  private String ki;
  private String maxKi;
  private String race;
  private String gender;
  @Column(columnDefinition = "TEXT")
  private String description;
  private String image;
  private String affiliation;
  @CreationTimestamp
  private Date createdAt;

  
  @UpdateTimestamp
  private Date updatedAt;

  public CharacterD() {
  }

  public CharacterD(String name, String ki, String maxKi, String race, String gender, String description, String image,
      String affiliation, Date deletedAt) {
    this.name = name;
    this.ki = ki;
    this.maxKi = maxKi;
    this.race = race;
    this.gender = gender;
    this.description = description;
    this.image = image;
    this.affiliation = affiliation;
    this.createdAt = deletedAt;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getKi() {
    return ki;
  }

  public void setKi(String ki) {
    this.ki = ki;
  }

  public String getMaxKi() {
    return maxKi;
  }

  public void setMaxKi(String maxKi) {
    this.maxKi = maxKi;
  }

  public String getRace() {
    return race;
  }

  public void setRace(String race) {
    this.race = race;
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getImage() {
    return image;
  }

  public void setImage(String image) {
    this.image = image;
  }

  public String getAffiliation() {
    return affiliation;
  }

  public void setAffiliation(String affiliation) {
    this.affiliation = affiliation;
  }

  public Date getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Date deletedAt) {
    this.createdAt = deletedAt;
  }

  public Date getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(Date updatedAt) {
    this.updatedAt = updatedAt;
  }

}
