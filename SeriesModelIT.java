/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package menustructure;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 *
 * @author lab_services_student
 */
public class SeriesModelIT {
    
    public SeriesModelIT() {

    }


    @Before
    public void setUp() {
        // Clear the series list before each test
        SeriesModel.clearSeries();
    }

    // =========================
    // ADD / CAPTURE SERIES TEST
    // =========================
    @Test
    public void testCaptureNewSeries() {
        SeriesModel series = new SeriesModel("S001", "My Show", 12, 10);
        SeriesModel.addSeries(series);

        SeriesModel result = SeriesModel.searchSeries("S001");

        assertNotNull(result);
        assertEquals("My Show", result.getSeriesName());
        assertEquals(12, result.getSeriesAge());
        assertEquals(10, result.getNumberOfEpisodes());
    }

    // =========================
    // SEARCH SERIES TESTS
    // =========================
    @Test
    public void testSearchSeries_Valid() {
        SeriesModel series = new SeriesModel("S002", "Search Show", 10, 8);
        SeriesModel.addSeries(series);

        SeriesModel result = SeriesModel.searchSeries("S002");

        assertTrue(result != null);
        assertEquals("Search Show", result.getSeriesName());
    }

    @Test
    public void testSearchSeries_NotFound() {
        SeriesModel result = SeriesModel.searchSeries("S999");
        assertTrue(result == null);
    }

    // =========================
    // UPDATE SERIES TEST
    // =========================
    @Test
    public void testUpdateSeries() {
        SeriesModel series = new SeriesModel("S003", "Old Show", 14, 12);
        SeriesModel.addSeries(series);

        boolean updated = SeriesModel.updateSeries("S003", "Updated Show", 16, 15);
        assertTrue(updated);

        SeriesModel updatedSeries = SeriesModel.searchSeries("S003");
        assertEquals("Updated Show", updatedSeries.getSeriesName());
        assertEquals(16, updatedSeries.getSeriesAge());
        assertEquals(15, updatedSeries.getNumberOfEpisodes());
    }

    // =========================
    // DELETE SERIES TEST
    // =========================
    @Test
    public void testDeleteSeries() {
        SeriesModel series = new SeriesModel("S004", "Delete Show", 12, 10);
        SeriesModel.addSeries(series);

        boolean deleted = SeriesModel.deleteSeries("S004");
        assertTrue(deleted);
        assertTrue(SeriesModel.searchSeries("S004") == null);
    }

    @Test
    public void testDeleteSeries_NotFound() {
        boolean deleted = SeriesModel.deleteSeries("S999");
        assertFalse(deleted);
    }

    // =========================
    // AGE VALIDATION TESTS
    // =========================
    @Test
    public void testValidSeriesAge() {
        assertTrue(SeriesModel.isValidAge(2));
        assertTrue(SeriesModel.isValidAge(10));
        assertTrue(SeriesModel.isValidAge(18));
    }

    @Test
    public void testInvalidSeriesAge() {
        assertFalse(SeriesModel.isValidAge(1));
        assertFalse(SeriesModel.isValidAge(19));
        assertFalse(SeriesModel.isValidAge(-5));
    }

    // =========================
    // PRINT SERIES REPORT TEST
    // =========================
    @Test
    public void testPrintSeriesReport() {
        SeriesModel series1 = new SeriesModel("S005", "Report Show 1", 10, 5);
        SeriesModel series2 = new SeriesModel("S006", "Report Show 2", 12, 8);
        SeriesModel.addSeries(series1);
        SeriesModel.addSeries(series2);

        String report = SeriesModel.printSeriesReport();
        assertTrue(report.contains("S005"));
        assertTrue(report.contains("Report Show 1"));
        assertTrue(report.contains("S006"));
        assertTrue(report.contains("Report Show 2"));
    }
}


