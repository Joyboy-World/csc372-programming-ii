/*
 * CSC372 Module 4 Critical Thinking - Creating an Abstract Class Shape
 * Cylinder: surface area = 2 * pi * r^2 + 2 * pi * r * h, volume = pi * r^2 * h.
 */
public class Cylinder extends Shape {
    private final double radius;
    private final double height;

    public Cylinder(double radius, double height) {
        super("Cylinder");
        this.radius = requireNonNegative(radius, "radius");
        this.height = requireNonNegative(height, "height");
    }

    @Override
    public double surface_area() {
        return 2 * Math.PI * radius * radius + 2 * Math.PI * radius * height;
    }

    @Override
    public double volume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    protected String dimensions() {
        return String.format("(radius %.2f, height %.2f)", radius, height);
    }
}
