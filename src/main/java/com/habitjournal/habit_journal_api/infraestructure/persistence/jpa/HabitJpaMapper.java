package com.habitjournal.habit_journal_api.infraestructure.persistence.jpa;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.LogEntry;
import com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.entity.HabitEntity;
import com.habitjournal.habit_journal_api.infraestructure.persistence.jpa.entity.LogEntryEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class HabitJpaMapper {

    public HabitEntity toEntity(Habit domain) {
        HabitEntity habitEntity = new HabitEntity();
        habitEntity.setId(domain.getId());
        habitEntity.setName(domain.getName());
        if(domain.getLogEntries() != null) {
            List<LogEntryEntity> logs = domain.getLogEntries().stream().map(
                    logD -> {
                        LogEntryEntity logEntity = new LogEntryEntity();
                        logEntity.setEntryDate(logD.getEntryDate());
                        logEntity.setHabit(habitEntity);
                        return logEntity;
                    }).collect(Collectors.toList());
            habitEntity.setLogEntries(logs);
        }
        return habitEntity;
    }

    public Habit toDomain(HabitEntity entity) {
        Habit domain = new Habit();
        domain.setId(entity.getId());
        domain.setName(entity.getName());

        if(domain.getLogEntries() != null) {
            List<LogEntry> logs = entity.getLogEntries().stream().map(logEntity -> {
                        LogEntry log = new LogEntry();
                        log.setEntryDate(logEntity.getEntryDate());
                        return log;
                    }).collect(Collectors.toList());
            domain.setLogEntries(logs);
        }
        return domain;
    }


}
