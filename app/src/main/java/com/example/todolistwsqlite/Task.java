package com.example.todolistwsqlite;

public class Task {
    private String name;
    private String deadline;
    private int duration;
    private String description;

    public Task(String name, String deadline, int duration, String description) {
        this.name = name;
        this.deadline = deadline;
        this.duration = duration;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDeadline() {
        return deadline;
    }

    public int getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name + "\nDue on: " + deadline +
                "   #Days needed: " + duration +
                "\nDetails: " + description;
    }
}
