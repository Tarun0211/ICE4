/*
 * Author: Tarun Parmar
 * Assignment: ICE 4
 * Description: A functional console-based Task Manager application.
 */

package taskmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        try (Scanner input = new Scanner(System.in)) {
            boolean running = true;
            
            System.out.println("--- Welcome to Tarun's Task Manager ---");
            
            while (running) {
                System.out.println("\nOptions: 1. Add Task | 2. View Tasks | 3. Remove Task | 4. Exit");
                System.out.print("Select an option: ");
                
                String choice = input.nextLine();
                
                switch (choice) {
                    case "1" -> {
                        System.out.print("Enter the task description: ");
                        String task = input.nextLine();
                        tasks.add(task);
                        System.out.println("Task added successfully!");
                    }
                    
                    case "2" -> {
                        System.out.println("\n--- Your Current Tasks ---");
                        if (tasks.isEmpty()) {
                            System.out.println("Your list is empty.");
                        } else {
                            for (int i = 0; i < tasks.size(); i++) {
                                System.out.println((i + 1) + ". " + tasks.get(i));
                            }
                        }
                    }
                    
                    case "3" -> {
                        if (tasks.isEmpty()) {
                            System.out.println("Nothing to remove.");
                        } else {
                            System.out.print("Enter task number to remove: ");
                            int index = Integer.parseInt(input.nextLine()) - 1;
                            if (index >= 0 && index < tasks.size()) {
                                System.out.println("Removed: " + tasks.remove(index));
                            } else {
                                System.out.println("Invalid task number.");
                            }
                        }
                    }
                    
                    case "4" -> {
                        running = false;
                        System.out.println("Exiting... Have a productive day, Tarun!");
                    }
                    
                    default -> System.out.println("Invalid choice. Please try again.");
                } //Updated By Tarun on January 28 14:58 EST
                //Updated By Tarun on January 28 15:51 EST
            }
        }
    }
}