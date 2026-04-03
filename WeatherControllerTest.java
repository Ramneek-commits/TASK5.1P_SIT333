package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] hourlyTemperatures;
    private static int nHours;

    @BeforeClass
    public static void setUpBeforeClass() {
        System.out.println("=== setUpBeforeClass ===");

        // I create the controller only once before all tests start.
        wController = WeatherController.getInstance();

        // I read and store all hourly temperatures once so I can reuse them.
        nHours = wController.getTotalHours();
        hourlyTemperatures = new double[nHours];

        for (int i = 0; i < nHours; i++) {
            hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);
        }
    }

    @AfterClass
    public static void tearDownAfterClass() {
        System.out.println("=== tearDownAfterClass ===");

        // I close the controller only once after all tests finish.
        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "s223927982";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Ramneek Singh Bhangu";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Arrange: I manually calculate the expected minimum value.
        double expectedMin = hourlyTemperatures[0];
        for (int i = 1; i < nHours; i++) {
            if (hourlyTemperatures[i] < expectedMin) {
                expectedMin = hourlyTemperatures[i];
            }
        }

        // Act: I get the cached minimum from the controller.
        double actualMin = wController.getTemperatureMinFromCache();

        // Assert: I compare the expected and actual values.
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Arrange: I manually calculate the expected maximum value.
        double expectedMax = hourlyTemperatures[0];
        for (int i = 1; i < nHours; i++) {
            if (hourlyTemperatures[i] > expectedMax) {
                expectedMax = hourlyTemperatures[i];
            }
        }

        // Act: I get the cached maximum from the controller.
        double actualMax = wController.getTemperatureMaxFromCache();

        // Assert: I compare the expected and actual values.
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Arrange: I manually calculate the expected average value.
        double sum = 0;
        for (int i = 0; i < nHours; i++) {
            sum += hourlyTemperatures[i];
        }
        double expectedAverage = sum / nHours;

        // Act: I get the cached average from the controller.
        double actualAverage = wController.getTemperatureAverageFromCache();

        // Assert: I compare the expected and actual values.
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
        /*
         * I have left this unchanged because it belongs to the later task,
         * not the current pass task.
         */
    }
}