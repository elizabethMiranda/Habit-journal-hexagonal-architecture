package com.habitjournal.habit_journal_api.infraestructure.web.controller.dto;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.LogEntry;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class HabitdtoMapper {

    public Habit toDomain(HabitRequestDTO habit) {
            Habit habitData = new Habit();
            habitData.setName(habit.getName());
            if(habit.getLogs() != null) {
                List<LogEntry> logs = habit.getLogs().stream().map(
                        localDate -> {
                            LogEntry log = new LogEntry();
                            log.setEntryDate(localDate);
                            return log;
                        })
                        .toList();
            }
            return habitData;
    }

    public HabitResponseDTO toHabitResponseDTO(Habit habit) {
        List<LocalDateTime> logDates = habit.getLogEntries().stream()
                .map(LogEntry::getEntryDate).toList();
        return new HabitResponseDTO(habit.getId(),  habit.getName(), logDates);
    }

}
