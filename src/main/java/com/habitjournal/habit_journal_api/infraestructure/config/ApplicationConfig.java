package com.habitjournal.habit_journal_api.infraestructure.config;

import com.habitjournal.habit_journal_api.application.services.HabitService;
import com.habitjournal.habit_journal_api.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habit_journal_api.domain.ports.out.HabitRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {


    @Bean
    public HabitRepositoryPort habitRepositoryPort(HabitRepositoryPort habitRepositoryPort) {
        return habitRepositoryPort;
    }

    @Bean
    public CreateHabitUseCase createHabitUseCase(HabitRepositoryPort habitRepositoryPort) {
        return new HabitService(habitRepositoryPort);
    }


}
