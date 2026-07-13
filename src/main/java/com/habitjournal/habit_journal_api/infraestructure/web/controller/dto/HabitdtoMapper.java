package com.habitjournal.habit_journal_api.infraestructure.web.controller.dto;

import com.habitjournal.habit_journal_api.domain.Habit;
import org.springframework.stereotype.Component;

@Component
public class HabitdtoMapper {

    public Habit toDomain(HabitRequestDTO habit) {
            Habit habitData = new Habit();
            habitData.setName(habit.getName());
            return habitData;
    }

    public HabitResponseDTO toHabitResponseDTO(Habit habit) {
        return new HabitResponseDTO(habit.getId(),  habit.getName());
    }

}
