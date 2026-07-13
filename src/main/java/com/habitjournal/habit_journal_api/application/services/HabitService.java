package com.habitjournal.habit_journal_api.application.services;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.ports.out.HabitRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class HabitService implements HabitRepositoryPort {

    private final HabitRepositoryPort habitRepositoryPort;

    @Override
    public Habit save(Habit habit) {
        return null;
    }
}
