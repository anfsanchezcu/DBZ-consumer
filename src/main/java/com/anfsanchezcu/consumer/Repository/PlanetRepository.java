package com.anfsanchezcu.consumer.Repository;

import org.springframework.data.repository.CrudRepository;

import com.anfsanchezcu.consumer.Entity.Planet;

public interface PlanetRepository extends CrudRepository<Planet, Long> {

}
