public class QuantityMeasurementApp {

    private static final double EPSILON = 0.0001;

    // ------------------- FEET COMPARISON -------------------
    public boolean areEqualInFeet(Double value1, Double value2) {
        validate(value1, value2);
        return compare(value1, value2);
    }

    // ------------------- INCHES COMPARISON -------------------
    public boolean areEqualInInches(Double value1, Double value2) {
        validate(value1, value2);
        return compare(value1, value2);
    }

    // ------------------- COMMON VALIDATION -------------------
    private void validate(Double value1, Double value2) {
        if (value1 == null || value2 == null) {
            throw new IllegalArgumentException("Input values cannot be null.");
        }

        if (value1.isNaN() || value2.isNaN()) {
            throw new IllegalArgumentException("Input values must be valid numbers.");
        }

        if (value1.isInfinite() || value2.isInfinite()) {
            throw new IllegalArgumentException("Input values cannot be infinite.");
        }
    }

    // ------------------- COMMON COMPARISON -------------------
    private boolean compare(Double value1, Double value2) {
        return Math.abs(value1 - value2) < EPSILON;
    }

    // ------------------- MAIN METHOD (DEMO) -------------------
    public static void main(String[] args) {

        QuantityMeasurementApp app = new QuantityMeasurementApp();

        try {
            // FEET
            Double feet1 = 5.0;
            Double feet2 = 5.00001;
            System.out.println("Feet Equal: " + app.areEqualInFeet(feet1, feet2));

            // INCHES
            Double inch1 = 12.0;
            Double inch2 = 12.00005;
            System.out.println("Inches Equal: " + app.areEqualInInches(inch1, inch2));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}