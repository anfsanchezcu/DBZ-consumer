package com.anfsanchezcu.consumer.dto;

import java.util.List;

public class PlanetResponseDTO {
  private List<PlanetDTO> items;

  public List<PlanetDTO> getItems() {
    return items;
  }

  public void setItems(List<PlanetDTO> items) {
    this.items = items;
  }
}