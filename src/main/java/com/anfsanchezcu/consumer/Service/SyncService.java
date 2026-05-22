package com.anfsanchezcu.consumer.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.anfsanchezcu.consumer.Entity.CharacterD;
import com.anfsanchezcu.consumer.Entity.Planet;
import com.anfsanchezcu.consumer.Entity.CharacterD;
import com.anfsanchezcu.consumer.Repository.CharacterRepository;
import com.anfsanchezcu.consumer.Repository.PlanetRepository;
import com.anfsanchezcu.consumer.dto.CharacterDTO;
import com.anfsanchezcu.consumer.dto.CharacterResponseDTO;
import com.anfsanchezcu.consumer.dto.PlanetDTO;
import com.anfsanchezcu.consumer.dto.PlanetResponseDTO;

//Servicio que hace los llamados cada 5 min
@Service
public class SyncService {

  @Autowired
  private final ExternalAPIService externalApiService;
  @Autowired
  private final PlanetRepository PlanetRepository;
  @Autowired
  private final CharacterRepository CharacterRepository;

  public SyncService(ExternalAPIService externalApiService, PlanetRepository planetRepository,
      CharacterRepository characterRepository) {
    this.externalApiService = externalApiService;
    this.PlanetRepository = planetRepository;
    this.CharacterRepository = characterRepository;
  }

  // Cada 5 minutos se ejecuta este método
  @Scheduled(fixedRate = 3000)
  public void sync() {

    syncCharacters();
    syncPlanets();

    /* externalApiService.auxMethod(); */

  }

  @Transactional(readOnly = false)
  public void syncCharacters() {
    CharacterResponseDTO characterResponse = externalApiService.fetchCharacters();

    for (CharacterDTO characterDTO : characterResponse.getItems()) {
      CharacterD ch = new CharacterD();
      ch.setName(characterDTO.getName());
      ch.setKi(characterDTO.getKi());
      ch.setMaxKi(characterDTO.getMaxKi());
      ch.setRace(characterDTO.getRace());
      ch.setGender(characterDTO.getGender());
      ch.setDescription(characterDTO.getDescription());
      ch.setImage(characterDTO.getImage());
      ch.setAffiliation(characterDTO.getAffiliation());
      ch.setCreatedAt(new java.util.Date());
      ch.setUpdatedAt(new java.util.Date());

      CharacterRepository.save(ch);
    }

  }

  @Transactional(readOnly = false)
  public void syncPlanets() {
    PlanetResponseDTO planets = externalApiService.fetchPlanets();

    for (PlanetDTO planetDTO : planets.getItems()) {

      Planet planet = new Planet();

      planet.setName(planetDTO.getName());
      planet.setDescription(planetDTO.getDescription());
      planet.setImage(planetDTO.getImage());
      planet.setCreatedAt(new java.util.Date());
      planet.setUpdatedAt(new java.util.Date());
      PlanetRepository.save(planet);
    }
  }
}