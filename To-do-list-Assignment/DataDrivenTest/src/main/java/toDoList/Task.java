package toDoList;

import java.io.Serializable;
import java.time.*;
import java.util.Scanner;

public class Task implements Serializable {

    private String name;
    private String project;
    private boolean status;
    private LocalDate dueDate;

    /**
     * Default constructor
     */
    public Task() {
        this.status = false;
    }

    /**
     * Constructor with all fields
     */
    public Task(String name, String project, LocalDate dueDate, boolean status) {
        this.setName(name);         // Uses validation
        this.setProject(project);
        this.setDueDate(dueDate);   // Uses validation
        this.status = status;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) throws NullPointerException {
        if (name == null || name.trim().equals("")) {
            throw new NullPointerException("Name can't be empty.");
        }
        this.name = name;
    }

    public String getProject() {
        return this.project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) throws DateTimeException {
        if (dueDate.compareTo(LocalDate.now()) < 0) {
            throw new DateTimeException("You entered the date in the past!");
        }
        this.dueDate = dueDate;
    }

    public boolean getStatus() {
        return status;
    }

    public void markAsDone() {
        this.status = true;
    }

    public void createTask() {
        Scanner userInput = new Scanner(System.in);

        System.out.println("\nPlease enter Task's Name: ");
        this.setName(userInput.nextLine());

        System.out.println("Please enter Task's Project: ");
        this.setProject(userInput.nextLine());

        System.out.println("Please enter Task's Due Date (YYYY-MM-DD): ");
        this.setDueDate(LocalDate.parse(userInput.nextLine()));
    }

    @Override
    public String toString() {
        return "\n====================\nTASK: " + name +
               "\nPROJECT: " + project +
               "\nDUE DATE: " + dueDate +
               "\nSTATUS: " + (status ? "Done" : "Not Done\n====================");
    }
}
