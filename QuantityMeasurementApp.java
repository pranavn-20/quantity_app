public class QuantityMeasurementApp {

    // Method to check equality of two values in feet
    public boolean areEqual(Double value1, Double value2) {

        // Validate inputs
        if (value1 == null || value2 == null) {
            throw new IllegalArgumentException("Input values cannot be null.");
        }

        // Check if values are valid numbers
        if (value1.isNaN() || value2.isNaN()) {
            throw new IllegalArgumentException("Input values must be valid numbers.");
        }

        // Optional: handle floating point precision issues
        double epsilon = 0.0001;

        // Compare values
        return Math.abs(value1 - value2) < epsilon;
    }

    public static void main(String[] args) {

        QuantityMeasurementApp app = new QuantityMeasurementApp();

        try {
            // Example inputs
            Double value1 = 5.0;
            Double value2 = 5.00001;

            boolean result = app.areEqual(value1, value2);

            if (result) {
                System.out.println("The two values are equal.");
            } else {
                System.out.println("The two values are NOT equal.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
}
