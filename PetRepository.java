package com.atividadePet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.atividadePet.Entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long>{

}
