package toDoList;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    private ArrayList<Task> toDoList = new ArrayList<>();

    public ArrayList<Task> getToDoList() {
        return toDoList;
    }

    public void addTask() {
        Task task = new Task();
        task.createTask();
        toDoList.add(task);
        System.out.println("\nTask is successfully added!");
    }

    public Task findTaskByName() {
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();

        for (Task task : toDoList) {
            if (task.getName().trim().equalsIgnoreCase(userInput))
                return task;
        }
        System.err.println("You don't have a task with that name.");
        return null;
    }

    public boolean removeTask() {
        System.out.println("\nPlease enter a name of a task you would like to remove:");
        Task task = this.findTaskByName();

        if (task != null) {
            toDoList.remove(task);
            System.out.println("\nTask has been successfully removed");
            return true;
        } else {
            return false;
        }
    }

    public ArrayList<Task> findTasksUnderSameProject() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasksUnderSameProject = new ArrayList<>();

        System.out.println("\nPlease enter a project name:");
        String userProjectInput = scanner.nextLine();

        for (Task task : toDoList) {
            if (task.getProject().trim().equalsIgnoreCase(userProjectInput)) {
                tasksUnderSameProject.add(task);
            }
        }

        if (tasksUnderSameProject.isEmpty())
            System.out.println("\nYou have no tasks under that project on your ToDoListy...");

        return tasksUnderSameProject;
    }

    public ArrayList<Task> findTasksWithSameDueDate() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasksWithSameDueDate = new ArrayList<>();

        System.out.println("\nPlease enter a due date (YYYY-MM-DD):");
        String usersDateInput = scanner.nextLine();

        for (Task task : toDoList) {
            if (task.getDueDate().toString().trim().equalsIgnoreCase(usersDateInput)) {
                tasksWithSameDueDate.add(task);
            }
        }

        if (tasksWithSameDueDate.isEmpty())
            System.out.println("\nYou have no tasks with that due date on your ToDoListy...");

        return tasksWithSameDueDate;
    }

    public void showTasksByDateOrProject(String userChoice) {
        ArrayList<Task> sortedTasks;

        if (userChoice.equals("1")) {
            sortedTasks = this.findTasksWithSameDueDate();
            for (Task task : sortedTasks)
                System.out.println(task);

        } else if (userChoice.equals("2")) {
            sortedTasks = this.findTasksUnderSameProject();
            for (Task task : sortedTasks)
                System.out.println(task);
        } else {
            System.out.println("Returning to Main Menu...");
        }
    }

    public void editTask(String userChoice, Scanner newValue) {
        if (userChoice.equals("1") || userChoice.equals("2") || userChoice.equals("3")) {
            System.out.println("Please enter a name of a task you would like to edit:");
            Task task = this.findTaskByName();

            if (task != null) {
                switch (userChoice) {
                    case "1":
                        System.out.println("Please enter new name:");
                        task.setName(newValue.nextLine());
                        System.out.println("\nTask's name is successfully changed");
                        break;

                    case "2":
                        System.out.println("Please enter new project:");
                        task.setProject(newValue.nextLine());
                        System.out.println("\nTask's project is successfully changed");
                        break;

                    case "3":
                        System.out.println("Please enter new due date (YYYY-MM-DD):");
                        task.setDueDate(LocalDate.parse(newValue.nextLine()));
                        System.out.println("\nTask's Due Date is successfully changed");
                        break;
                }
            }
        }
        System.out.println("\nReturning to Main Menu...");
    }

    public int completedTasksCount() {
        int count = 0;
        for (Task task : toDoList) {
            if (task.getStatus()) {
                count++;
            }
        }
        return count;
    }

    public int notCompletedTasksCount() {
        int count = 0;
        for (Task task : toDoList) {
            if (!task.getStatus()) {
                count++;
            }
        }
        return count;
    }

    public boolean markTaskAsDoneOnTheList() {
        System.out.println("\nPlease enter a name of a task you would like to mark as done:");
        Task task = this.findTaskByName();

        if (!task.getStatus()) {
            task.markAsDone();
            System.out.println("\nTask is successfully marked as done!");
            return true;
        } else {
            System.out.println("\nTask is already marked as done!");
            return false;
        }
    }

    public void showFormattedList() {
        if (toDoList.size() == 0)
            System.err.println("\n>>>You don't have any tasks.");
        else
            System.out.println("\n>>>TO DO LIST:");
        for (Task task : toDoList) {
            System.out.println(task);
        }
    }

    public void writeToFile(String filename) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(filename);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(toDoList);
            objectOutputStream.close();
            fileOutputStream.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void readFromFile(String filename) {
        try {
            if (!Files.isReadable(Paths.get(filename))) {
                System.out.println(filename + " does not exists!");
            }

            FileInputStream fileInputStream = new FileInputStream(filename);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

            toDoList = (ArrayList<Task>) objectInputStream.readObject();

            objectInputStream.close();
            fileInputStream.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
