package com.habitjournal.habit_journal_api.application.exceptions;

public class DuplicatehabitExcepcion extends RuntimeException{

    public DuplicatehabitExcepcion(String name){
        super("Habit with name " + name + " already exists");
    }
}
