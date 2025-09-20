package model;

import java.time.LocalDate;

public class Project {
    public String id;            // 8 digits, first not 0
    public String name;
    public Category category;
    public double targetAmount;  // > 0
    public LocalDate deadline;   // must be in the future
    public double currentRaised; // starts at 0

    public Project(String id, String name, Category category, double targetAmount,
                   LocalDate deadline, double currentRaised) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.targetAmount = targetAmount;
        this.deadline = deadline;
        this.currentRaised = currentRaised;
    }
}
