package nje.hu.townsapp.repository;

import nje.hu.townsapp.model.Population;
import nje.hu.townsapp.model.PopulationId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PopulationRepository extends JpaRepository<Population, PopulationId> {
}
