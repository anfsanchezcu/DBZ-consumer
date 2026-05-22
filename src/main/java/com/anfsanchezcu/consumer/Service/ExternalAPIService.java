package com.anfsanchezcu.consumer.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.anfsanchezcu.consumer.dto.CharacterDTO;
import com.anfsanchezcu.consumer.dto.CharacterResponseDTO;
import com.anfsanchezcu.consumer.dto.PlanetDTO;
import com.anfsanchezcu.consumer.dto.PlanetResponseDTO;

//Se implemnta el cliente que consume API
@Service
public class ExternalAPIService {

  private final RestTemplate restTemplate;

  public ExternalAPIService(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  public void auxMethod() {

    String url = "https://dragonball-api.com/api/planets";
    String response = restTemplate.getForObject(url, String.class);

    System.out.println(response);
  }

  public PlanetResponseDTO fetchPlanets() {
    String url = "https://dragonball-api.com/api/planets";
    return restTemplate.getForObject(
        url,
        PlanetResponseDTO.class);
  }

  public CharacterResponseDTO fetchCharacters() {
    String url = "https://dragonball-api.com/api/characters";
    return restTemplate.getForObject(
        url,
        CharacterResponseDTO.class);
  }
}
