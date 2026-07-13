package com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.repository;

import com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.entity.HabitEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HabitJpaRepository extends JpaRepository<HabitEntity, Long> {

    Optional<HabitEntity> findByName(String name);

}
