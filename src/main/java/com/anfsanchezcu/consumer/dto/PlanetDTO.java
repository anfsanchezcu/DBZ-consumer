package com.anfsanchezcu.consumer.dto;


public class PlanetDTO {

  private Long id;
  private String name;
  private String description;
  private String image;
  private Boolean isDestroyed;
  private String deletedAt;

  public PlanetDTO() {
  }

  public PlanetDTO(Long id, String name, String description, String image,
      String deletedAt) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.image = image;
    this.deletedAt = deletedAt;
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

  public Boolean getIsDestroyed() {
    return isDestroyed;
  }

  public void setIsDestroyed(Boolean isDestroyed) {
    this.isDestroyed = isDestroyed;
  }

  public String getDeletedAt() {
    return deletedAt;
  }

  public void setDeletedAt(String deletedAt) {
    this.deletedAt = deletedAt;
  }
    
}
