/*
 * CSC372 Module 4 Critical Thinking - Creating an Abstract Class Shape
 * Sphere: surface area = 4 * pi * r^2, volume = 4/3 * pi * r^3.
 */
public class Sphere extends Shape {
    private final double radius;

    public Sphere(double radius) {
        super("Sphere");
        this.radius = requireNonNegative(radius, "radius");
    }

    @Override
    public double surface_area() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    public double volume() {
        return 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
    }

    @Override
    protected String dimensions() {
        return String.format("(radius %.2f)", radius);
    }
}
