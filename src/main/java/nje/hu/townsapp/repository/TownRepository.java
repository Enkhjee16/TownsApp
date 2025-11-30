package nje.hu.townsapp.repository;

import nje.hu.townsapp.model.Town;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TownRepository extends JpaRepository<Town, Integer> {
}
