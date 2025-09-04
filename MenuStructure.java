/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menustructure;

/**
 *
 * @author lab_services_student
 */


import java.util.ArrayList;
import java.util.Scanner;

public class MenuStructure {

    public static void main(String[] args) {
        // Start the application by launching the menu
        menuSample();
    }

    public static void menuSample() {
        Scanner readInput = new Scanner(System.in);

        while (true) { // loop to allow returning to menu
            System.out.println("LATEST series - 2025");
            System.out.println("****************************************************************");
            System.out.println("Enter (1) to launch menu or any other key to exit: ");
            String userInput = readInput.nextLine();

            if (!userInput.equals("1")) {
                System.out.println("Exiting application...");
                break; // exit the loop and program
            }

            ArrayList<String> menuItems = new ArrayList<>();
            menuItems.add("1. Capture a new series");
            menuItems.add("2. Search for a series");
            menuItems.add("3. Update Series ");
            menuItems.add("4. Delete a series");
            menuItems.add("5. Print Series Report");
            menuItems.add("6. Exit Application");

            boolean exitMenu = false;

            while (!exitMenu) {
                System.out.println("Menu Items:");
                for (String item : menuItems) {
                    System.out.println(item);
                }

                System.out.print("Enter your choice: ");
                String choice = readInput.nextLine();

                switch (choice) {
                    case "1":
                        SeriesModel.captureNewSeries();
                        break;
                    case "2":
                        SeriesModel.searchSeries();
                        break;
                    case "3":
                        SeriesModel.updateSeries();
                        break;
                    case "4":
                        SeriesModel.deleteSeries();
                        break;
                    case "5":
                        SeriesModel.printSeriesReport();
                        break;
                    case "6":
                        System.out.println("Exiting application...");
                        exitMenu = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        continue;
                }

                if (!choice.equals("6")) { // only ask if they didn’t choose Exit
                    System.out.println("Enter (1) to return to the menu or any other key to exit:");
                    String returnChoice = readInput.nextLine();
                    if (!returnChoice.equals("1")) {
                        System.out.println("Exiting application...");
                        exitMenu = true;
                    }
                }
            }
            break; // exit outer loop after menu ends
        }

        readInput.close();
    }
}


class SeriesModel {

    // Static so methods can access them directly
    static ArrayList<String> seriesIDs = new ArrayList<>();
    static ArrayList<String> seriesNames = new ArrayList<>();
    static ArrayList<String> seriesAges = new ArrayList<>();
    static ArrayList<Integer> seriesNumberOfEpisodes = new ArrayList<>();
    static Scanner readInput = new Scanner(System.in);

    public static void captureNewSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("****************************************************************");

        System.out.print("Enter Series ID: ");
        String id = readInput.nextLine();

        System.out.print("Enter Series Name: ");
        String name = readInput.nextLine();

        int age = 0;
        while (age < 2 || age > 18) {
            System.out.print("Enter Series Age Restriction: ");
            String ageInput = readInput.nextLine();
            if (isNumeric(ageInput)) {
                age = Integer.parseInt(ageInput);
                if (age < 2 || age > 18) {
                    System.out.println("You have entered an incorrect series age. Please re-enter the series age.");
                }
            
            }
        }

        System.out.print("Enter Number of Episodes for " + name + ": ");
        int episodes = Integer.parseInt(readInput.nextLine());

        // Save to arrays
        seriesIDs.add(id);
        seriesNames.add(name);
        seriesAges.add(String.valueOf(age));
        seriesNumberOfEpisodes.add(episodes);

        System.out.println("Series captured successfully!");
        System.out.println("-------------------------------------------------------------------------------------");
    }

    public static void searchSeries() {
        System.out.print("Enter Series ID to search: ");
        String searchID = readInput.nextLine();

        int index = seriesIDs.indexOf(searchID);
        if (index != -1) {
            System.out.println("-------------------------------------------------------------------------------------");
            System.out.println("ID: " + seriesIDs.get(index));
            System.out.println("Name: " + seriesNames.get(index));
            System.out.println("Age Restriction: " + seriesAges.get(index));
            System.out.println("Number of Episodes: " + seriesNumberOfEpisodes.get(index));
            System.out.println("-------------------------------------------------------------------------------------");
        } else {
            System.out.println("--------------------------------------------------------------------------------------");
            System.out.println("Series with ID " + searchID + " was not found.");
        }
    }

    // Helper to check if string is numeric
    private static boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public static void updateSeries() {
        System.out.print("Enter Series ID to update: ");
        String updateID = readInput.nextLine();
    
        int index = seriesIDs.indexOf(updateID);
        if (index != -1) {
            System.out.print("Enter new Series Name: ");
            String newName = readInput.nextLine();
            seriesNames.set(index, newName);
    
            int newAge = 0;
            while (newAge < 2 || newAge > 18) {
                System.out.print("Enter new Series Age Restriction: ");
                String ageInput = readInput.nextLine();
                if (isNumeric(ageInput)) {
                    newAge = Integer.parseInt(ageInput);
                    if (newAge < 2 || newAge > 18) {
                        System.out.println("You have entered an incorrect series age. Please re-enter the series age.");
                    }
                
                }
            }
            seriesAges.set(index, String.valueOf(newAge));
            System.out.println("Series name and age restriction updated successfully!");
            System.out.println("-------------------------------------------------------------------------------------");
        } else {
            System.out.println("Series with ID " + updateID + " was not found.");
            System.out.println("-------------------------------------------------------------------------------------");
        }
    }
    public static void deleteSeries() {
        System.out.print("Enter Series ID to delete: ");
        String deleteID = readInput.nextLine();
    
        int index = seriesIDs.indexOf(deleteID);
        if (index != -1) {
            seriesIDs.remove(index);
            seriesNames.remove(index);
            seriesAges.remove(index);
            seriesNumberOfEpisodes.remove(index);
            System.out.println("Series with ID " + deleteID + " has been deleted.");
            System.out.println("-------------------------------------------------------------------------------------");
        } else {
            System.out.println("Series with ID " + deleteID + " was not found.");
            System.out.println("-------------------------------------------------------------------------------------");
        }
        }
        public static void printSeriesReport() {
    System.out.println("SERIES REPORT");
    System.out.println("****************************************************************");

    if (seriesIDs.isEmpty()) {
        System.out.println("No series available to display.");
    } else {
        for (int i = 0; i < seriesIDs.size(); i++) {
            System.out.println("-------------------------------------------------------------------------------------");
            System.out.println("Series ID: " + seriesIDs.get(i));
            System.out.println("Series Name: " + seriesNames.get(i));
            System.out.println("Age Restriction: " + seriesAges.get(i));
            System.out.println("Number of Episodes: " + seriesNumberOfEpisodes.get(i));
        }
    }
    System.out.println("****************************************************************");
}
}




        
