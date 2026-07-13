package com.habitjournal.habit_journal_api.infraestructure.web.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HabitRequestDTO {
    @NotBlank(message="El nombre del hábito no puede estar vacio")
    private String name;
}
