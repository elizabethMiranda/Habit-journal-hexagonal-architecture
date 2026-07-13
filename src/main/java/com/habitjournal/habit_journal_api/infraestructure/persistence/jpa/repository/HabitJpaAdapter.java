package com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.repository;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.HabitMapper;
import com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.entity.HabitEntity;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class HabitJpaAdapter implements HabitRepositoryPort {

    private final HabitJpaRepository habitJpaRepository;
    private final HabitMapper habitMapper;

    @Override
    public Habit save(Habit habit) {
        HabitEntity habitEntity = new HabitEntity();
        habitEntity.setName(habit.getName());

        HabitEntity savedHabitEntity = habitJpaRepository.save(habitEntity);

        return habitMapper.toDomain(savedHabitEntity);
    }

    @Override
    public Optional<Habit> findByName(String name) {
        return habitJpaRepository.findByName(name).map(habitMapper::toDomain);
    }

}
