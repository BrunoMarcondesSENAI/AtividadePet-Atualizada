package com.atividadePet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.atividadePet.Entity.Chip;

public interface ChipRepository extends JpaRepository <Chip, Long> {

}
