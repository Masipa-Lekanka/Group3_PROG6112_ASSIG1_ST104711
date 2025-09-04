/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package menustructure;

/**
 *
 * @author lab_services_student
 */
import java.util.ArrayList;
import java.util.List;

public class SeriesModel {

    // Private fields
    private String seriesID;
    private String seriesName;
    private int seriesAge;
    private int numberOfEpisodes;

    // Constructor
    public SeriesModel(String seriesID, String seriesName, int seriesAge, int numberOfEpisodes) {
        this.seriesID = seriesID;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.numberOfEpisodes = numberOfEpisodes;
    }

    // --- Getters and Setters ---
    public String getSeriesID() { return seriesID; }
    public void setSeriesID(String seriesID) { this.seriesID = seriesID; }

    public String getSeriesName() { return seriesName; }
    public void setSeriesName(String seriesName) { this.seriesName = seriesName; }

    public int getSeriesAge() { return seriesAge; }
    public void setSeriesAge(int seriesAge) { this.seriesAge = seriesAge; }

    public int getNumberOfEpisodes() { return numberOfEpisodes; }
    public void setNumberOfEpisodes(int numberOfEpisodes) { this.numberOfEpisodes = numberOfEpisodes; }

    // --- Static storage ---
    public static List<SeriesModel> seriesList = new ArrayList<>();

    // ADD SERIES
    public static void addSeries(SeriesModel series) {
        seriesList.add(series);
    }

    public static void addSeries_SeriesAlreadyExists(SeriesModel series) {
        if (searchSeries(series.getSeriesID()) == null) {
            seriesList.add(series);
        }
    }

    // SEARCH SERIES
    public static SeriesModel searchSeries(String seriesID) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesID().equals(seriesID)) {
                return s;
            }
        }
        return null;
    }

    public static SeriesModel searchSeries_SeriesNotFound(String seriesID) {
        return null;
    }

    // UPDATE SERIES
    public static boolean updateSeries(String seriesID, String newName, int newAge, int newEpisodes) {
        SeriesModel s = searchSeries(seriesID);
        if (s != null) {
            s.setSeriesName(newName);
            s.setSeriesAge(newAge);
            s.setNumberOfEpisodes(newEpisodes);
            return true;
        }
        return false;
    }

    // DELETE SERIES
    public static boolean deleteSeries(String seriesID) {
        SeriesModel s = searchSeries(seriesID);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    public static boolean deleteSeries_SeriesNotFound(String seriesID) {
        return false;
    }

    // VALIDATE SERIES AGE
    public static boolean isValidAge(int age) {
        return age >= 2 && age <= 18;
    }

    public static boolean isInvalidAge(int age) {
        return !isValidAge(age);
    }

    // PRINT SERIES REPORT
    public static String printSeriesReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("SERIES REPORT\n");
        sb.append("****************************************************************\n");

        if (seriesList.isEmpty()) {
            sb.append("No series available to display.\n");
        } else {
            for (SeriesModel s : seriesList) {
                sb.append("Series ID: ").append(s.getSeriesID()).append("\n");
                sb.append("Series Name: ").append(s.getSeriesName()).append("\n");
                sb.append("Age Restriction: ").append(s.getSeriesAge()).append("\n");
                sb.append("Number of Episodes: ").append(s.getNumberOfEpisodes()).append("\n");
                sb.append("----------------------------------------------------------------\n");
            }
        }
        sb.append("****************************************************************\n");
        return sb.toString();
    }

    // UTILITY METHOD
    public static void clearSeries() {
        seriesList.clear();
    }

    public static List<SeriesModel> getSeriesList() {
        return seriesList;
    }
}


