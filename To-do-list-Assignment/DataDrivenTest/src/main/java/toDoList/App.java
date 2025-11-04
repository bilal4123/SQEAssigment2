package toDoList;

import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static String filename = "todolisty.obj";

    /**
     * main method to run the command line based "ToDoList" application
     *
     * @param args array of String holding command line parameters
     */
    public static void main(String[] args) {
        ToDoList toDoListy = new ToDoList();
        String choice = "0";

        try {
            toDoListy.readFromFile(filename);
            Scanner userInput = new Scanner(System.in);

            while (!choice.equals("6")) {
                Menus.mainMenu(toDoListy.completedTasksCount(), toDoListy.notCompletedTasksCount());
                choice = userInput.nextLine();

                switch (choice) {
                    case "1":
                        toDoListy.showFormattedList();
                        Menus.showListMenu();
                        toDoListy.showTasksByDateOrProject(userInput.nextLine());
                        break;

                    case "2":
                        toDoListy.addTask();
                        toDoListy.showFormattedList();
                        break;

                    case "3":
                        toDoListy.showFormattedList();
                        toDoListy.removeTask();
                        toDoListy.showFormattedList();
                        break;

                    case "4":
                        toDoListy.showFormattedList();
                        toDoListy.markTaskAsDoneOnTheList();
                        toDoListy.showFormattedList();
                        break;

                    case "5":
                        toDoListy.showFormattedList();
                        Menus.showEditTaskMenu();
                        toDoListy.editTask(userInput.nextLine(), userInput);
                        toDoListy.showFormattedList();
                        break;

                    case "6":
                        break;

                    default:
                        System.out.println("\nWe don't have that choice, please type a number from given choices!");
                        break;
                }
            }

            toDoListy.writeToFile(filename);
            System.out.println("\nYour ToDoListy is saved! Bye, Bye...");

        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(Arrays.toString(e.getStackTrace()));
        }
    }
}
