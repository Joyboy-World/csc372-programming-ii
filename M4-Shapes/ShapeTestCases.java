/*
 * CSC372 Module 4 Critical Thinking - additional test cases for the Shape hierarchy.
 * Each case prints the program's result next to a value worked out by hand.
 */
public class ShapeTestCases {
    public static void main(String[] args) {
        System.out.println("Test 1 - unit shapes (r = 1, h = 1), hand values in brackets:");
        Shape[] unit = {new Sphere(1), new Cylinder(1, 1), new Cone(1, 1)};
        String[] expected = {"[SA 4pi = 12.57, V 4pi/3 = 4.19]",
                             "[SA 4pi = 12.57, V pi = 3.14]",
                             "[SA pi(1 + sqrt 2) = 7.58, V pi/3 = 1.05]"};
        for (int i = 0; i < unit.length; i++) {
            System.out.println(unit[i] + "   " + expected[i]);
        }

        System.out.println();
        System.out.println("Test 2 - larger, non-integer dimensions:");
        Shape[] large = {new Sphere(10.5), new Cylinder(4.25, 12), new Cone(6, 8)};
        for (Shape shape : large) {
            System.out.println(shape);
        }

        System.out.println();
        System.out.println("Test 3 - zero radius (degenerate shapes):");
        System.out.println(new Sphere(0));

        System.out.println();
        System.out.println("Test 4 - negative radius is rejected:");
        try {
            new Cone(-2, 5);
        } catch (IllegalArgumentException ex) {
            System.out.println("Rejected: " + ex.getMessage());
        }
    }
}
