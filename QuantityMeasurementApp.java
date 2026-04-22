public class QuantityMeasurementApp {

    // ------------------- UNIT ENUM -------------------
    enum Unit {
        FEET,
        INCHES
    }

    // ------------------- GENERIC QUANTITY CLASS -------------------
    static class Quantity {

        private final Double value;
        private final Unit unit;
        private static final double EPSILON = 0.0001;

        public Quantity(Double value, Unit unit) {
            validate(value);
            this.value = value;
            this.unit = unit;
        }

        private void validate(Double value) {
            if (value == null) {
                throw new IllegalArgumentException("Value cannot be null");
            }
            if (value.isNaN()) {
                throw new IllegalArgumentException("Value cannot be NaN");
            }
            if (value.isInfinite()) {
                throw new IllegalArgumentException("Value cannot be infinite");
            }
        }

        public Double getValue() {
            return value;
        }

        public Unit getUnit() {
            return unit;
        }

        // Equality check (NO cross-unit comparison)
        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;

            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;

            // Units must match
            if (this.unit != other.unit) return false;

            return Math.abs(this.value - other.value) < EPSILON;
        }
    }

    // ------------------- APP LOGIC -------------------
    public boolean areEqual(Quantity q1, Quantity q2) {

        if (q1 == null || q2 == null) {
            throw new IllegalArgumentException("Quantities cannot be null");
        }

        return q1.equals(q2);
    }

    // ------------------- MAIN METHOD -------------------
    public static void main(String[] args) {

        QuantityMeasurementApp app = new QuantityMeasurementApp();

        try {
            // FEET
            Quantity feet1 = new Quantity(5.0, Unit.FEET);
            Quantity feet2 = new Quantity(5.00001, Unit.FEET);

            // INCHES
            Quantity inch1 = new Quantity(12.0, Unit.INCHES);
            Quantity inch2 = new Quantity(12.00001, Unit.INCHES);

            System.out.println("Feet Equal: " + app.areEqual(feet1, feet2));
            System.out.println("Inches Equal: " + app.areEqual(inch1, inch2));

            // Cross-unit (should be false)
            System.out.println("Feet vs Inches Equal: " + app.areEqual(feet1, inch1));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}