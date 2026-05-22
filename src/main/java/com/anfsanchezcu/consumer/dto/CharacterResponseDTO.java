package com.anfsanchezcu.consumer.dto;

import java.util.List;

public class CharacterResponseDTO {
  private List<CharacterDTO> items;

  public List<CharacterDTO> getItems() {
    return items;
  }

  public void setItems(List<CharacterDTO> items) {
    this.items = items;
  }
}
