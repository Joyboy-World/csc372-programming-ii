/*
 * CSC372 Module 4 Critical Thinking - Creating an Abstract Class Shape
 * Shape: the abstract base class. Every shape can report its surface area and volume,
 * but only a concrete subclass knows how to compute them.
 */
public abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double surface_area();

    public abstract double volume();

    // One output format shared by every subclass; each subclass adds its own dimensions.
    @Override
    public String toString() {
        return String.format("%-8s %s%n         surface area = %.2f, volume = %.2f",
                name, dimensions(), surface_area(), volume());
    }

    protected abstract String dimensions();

    // Shared guard for every subclass constructor: a dimension cannot be negative.
    protected static double requireNonNegative(double value, String label) {
        if (value < 0) {
            throw new IllegalArgumentException(label + " cannot be negative: " + value);
        }
        return value;
    }
}
