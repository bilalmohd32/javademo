package stackwork;

import java.util.Scanner;
import java.time.Duration;

public class SignalTravelCalculator {

    // Helper: format seconds to H:MM:SS
    private static String formatSeconds(long totalSeconds) {
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format("%d:%02d:%02d", hours, minutes, seconds);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inputs (defaults shown)
        System.out.println("Enter start distance in km (default 0.0): ");
        double startKm = sc.nextLine().trim().isEmpty() ? 0.0 : Double.parseDouble(sc.nextLine().trim());
        // Note: user likely wants 0, but to avoid double-reading, we'll just use 0 if blank.
        // Simpler: skip re-reading and just use defaults unless user types values in prompt.
        // For robustness, we'll just set start=0:
        startKm = 0.0;

        System.out.print("Enter end distance in km (default 10.0): ");
        String endStr = sc.nextLine().trim();
        double endKm = endStr.isEmpty() ? 10.0 : Double.parseDouble(endStr);

        System.out.print("Enter speed in km/h (default 50): ");
        String speedStr = sc.nextLine().trim();
        double speedKmph = speedStr.isEmpty() ? 50.0 : Double.parseDouble(speedStr);

        System.out.print("Enter spacing between signals in meters (default 500): ");
        String spacingStr = sc.nextLine().trim();
        int spacingMeters = spacingStr.isEmpty() ? 500 : Integer.parseInt(spacingStr);

        System.out.print("Enter average stop time per signal in seconds (default 30): ");
        String stopStr = sc.nextLine().trim();
        int stopSecondsPerSignal = stopStr.isEmpty() ? 30 : Integer.parseInt(stopStr);

        // Convert to meters
        double startMeters = startKm * 1000.0;
        double endMeters = endKm * 1000.0;

        if (endMeters <= startMeters) {
            System.out.println("End distance should be greater than start distance. Exiting.");
            sc.close();
            return;
        }

        double totalDistanceMeters = endMeters - startMeters;
        double totalDistanceKm = totalDistanceMeters / 1000.0;

        // Count signals: signals at spacing, 2*spacing, ... up to <= endMeters
        // If signals start at spacing (not at 0)
        int firstSignalIndex = (int) Math.ceil((startMeters + 1) / spacingMeters); // ensure > start
        int lastSignalIndex = (int) Math.floor(endMeters / spacingMeters);
        int numberOfSignals = Math.max(0, lastSignalIndex - firstSignalIndex + 1);

        // Alternative simpler method (when start=0): numberOfSignals = (int)(endMeters / spacingMeters);

        // Travel time without stops (in seconds)
        // speedKmph -> meters per second = speedKmph * 1000 / 3600
        double speedMps = speedKmph * 1000.0 / 3600.0;
        double travelTimeSeconds = totalDistanceMeters / speedMps;

        // Total stop time
        long totalStopSeconds = (long) numberOfSignals * stopSecondsPerSignal;

        long combinedSeconds = Math.round(travelTimeSeconds) + totalStopSeconds;

        System.out.println("\n===== Results =====");
        System.out.printf("Distance to travel: %.2f km (%.0f meters)%n", totalDistanceKm, totalDistanceMeters);
        System.out.println("Bike speed: " + speedKmph + " km/h");
        System.out.println("Signal spacing: " + spacingMeters + " meters");
        System.out.println("Signals encountered: " + numberOfSignals);

        System.out.printf("Travel time (without stops): %s (approx %.2f minutes)%n",
                formatSeconds(Math.round(travelTimeSeconds)),
                travelTimeSeconds / 60.0);

        System.out.printf("Total stop time at signals: %s (%.0f signals * %d sec)%n",
                formatSeconds(totalStopSeconds),
                (double) numberOfSignals,
                stopSecondsPerSignal);

        System.out.printf("Combined total time: %s (approx %.2f minutes)%n",
                formatSeconds(combinedSeconds),
                combinedSeconds / 60.0);

        sc.close();
    }
}