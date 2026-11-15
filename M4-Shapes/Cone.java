/*
 * CSC372 Module 4 Critical Thinking - Creating an Abstract Class Shape
 * Cone: surface area = pi * r^2 + pi * r * s, where the slant height s = sqrt(r^2 + h^2);
 * volume = 1/3 * pi * r^2 * h.
 */
public class Cone extends Shape {
    private final double radius;
    private final double height;

    public Cone(double radius, double height) {
        super("Cone");
        this.radius = requireNonNegative(radius, "radius");
        this.height = requireNonNegative(height, "height");
    }

    @Override
    public double surface_area() {
        double slant = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * radius + Math.PI * radius * slant;
    }

    @Override
    public double volume() {
        return Math.PI * radius * radius * height / 3.0;
    }

    @Override
    protected String dimensions() {
        return String.format("(radius %.2f, height %.2f)", radius, height);
    }
}
