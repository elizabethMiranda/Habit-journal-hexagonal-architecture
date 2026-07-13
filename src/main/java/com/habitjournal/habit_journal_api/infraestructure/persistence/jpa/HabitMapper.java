package com.habitjournal.habit_journal_api.infraestructure.persistence.jpa;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.entity.HabitEntity;
import org.springframework.stereotype.Component;

@Component
public class HabitMapper {

    public HabitEntity toEntity(Habit domain) {
        HabitEntity habitEntity = new HabitEntity();
        habitEntity.setId(domain.getId());
        habitEntity.setName(domain.getName());
        return habitEntity;
    }

    public Habit toDomain(HabitEntity entity) {
        Habit domain = new Habit();
        domain.setId(entity.getId());
        domain.setName(entity.getName());
        return domain;
    }


}
