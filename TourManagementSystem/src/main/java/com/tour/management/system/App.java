package com.tour.management.system;

import com.tour.management.system.dao.TourDao;
import com.tour.management.system.entity.Tour;
import com.tour.management.system.util.HibernateUtil;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class App {

    // Instantiate the DAO and Scanner once
    private static final TourDao tourDao = new TourDao();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        while (true) {
            printMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (choice) {
                    case 1:
                        addTour();
                        break;
                    case 2:
                        viewTourById();
                        break;
                    case 3:
                        viewAllTours();
                        break;
                    case 4:
                        updateTour();
                        break;
                    case 5:
                        deleteTour();
                        break;
                    case 6:
                        System.out.println("Exiting application. Goodbye! 👋");
                        HibernateUtil.shutdown(); // Cleanly close Hibernate resources
                        scanner.close();
                        return; // Exit the main method
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input from the scanner
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Tour Management System ---");
        System.out.println("1. Add a New Tour");
        System.out.println("2. View a Tour by ID");
        System.out.println("3. View All Tours");
        System.out.println("4. Update a Tour");
        System.out.println("5. Delete a Tour");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addTour() {
        try {
            System.out.print("Enter Tour Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();

            System.out.print("Enter Duration (in days): ");
            int duration = scanner.nextInt();

            System.out.print("Enter Price: ");
            double price = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            Tour newTour = new Tour(name, destination, duration, price);
            tourDao.saveTour(newTour);
            System.out.println("✅ Tour added successfully!");

        } catch (InputMismatchException e) {
            System.out.println("❌ Error: Invalid input type. Please try again.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    private static void viewTourById() {
        try {
            System.out.print("Enter the ID of the tour to view: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Tour tour = tourDao.getTourById(id);

            if (tour != null) {
                System.out.println("🔍 Tour Details: " + tour);
            } else {
                System.out.println("Tour with ID " + id + " not found.");
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Error: Invalid ID format. Please enter a number.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    private static void viewAllTours() {
        System.out.println("\n--- All Available Tours ---");
        List<Tour> tours = tourDao.getAllTours();
        if (tours.isEmpty()) {
            System.out.println("No tours found in the database.");
        } else {
            tours.forEach(System.out::println);
        }
    }

    private static void updateTour() {
        try {
            System.out.print("Enter the ID of the tour to update: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Tour tourToUpdate = tourDao.getTourById(id);
            if (tourToUpdate == null) {
                System.out.println("Tour with ID " + id + " not found.");
                return;
            }

            System.out.println("Updating Tour: " + tourToUpdate);
            System.out.print("Enter new Name (or press Enter to keep current): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) tourToUpdate.setName(name);

            System.out.print("Enter new Destination (or press Enter to keep current): ");
            String destination = scanner.nextLine();
            if (!destination.isEmpty()) tourToUpdate.setDestination(destination);

            System.out.print("Enter new Duration (or press Enter to keep current): ");
            String durationStr = scanner.nextLine();
            if (!durationStr.isEmpty()) tourToUpdate.setDurationDays(Integer.parseInt(durationStr));
            
            System.out.print("Enter new Price (or press Enter to keep current): ");
            String priceStr = scanner.nextLine();
            if (!priceStr.isEmpty()) tourToUpdate.setPrice(Double.parseDouble(priceStr));

            tourDao.updateTour(tourToUpdate);
            System.out.println("✅ Tour updated successfully!");

        } catch (InputMismatchException | NumberFormatException e) {
            System.out.println("❌ Error: Invalid input format. Please try again.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    private static void deleteTour() {
        try {
            System.out.print("Enter the ID of the tour to delete: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            // Check if the tour exists before attempting to delete
            if (tourDao.getTourById(id) != null) {
                tourDao.deleteTour(id);
                System.out.println("✅ Tour with ID " + id + " has been deleted successfully.");
            } else {
                System.out.println("Tour with ID " + id + " not found.");
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Error: Invalid ID format. Please enter a number.");
            scanner.nextLine(); // Clear the buffer
        }
    }
}