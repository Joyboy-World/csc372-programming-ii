/*
 * CSC372 Module 4 Critical Thinking - Creating an Abstract Class Shape
 * ShapeArray: the driver. Builds one sphere, one cylinder and one cone, stores them in
 * an array of the abstract type Shape, and prints each through its toString().
 */
public class ShapeArray {
    public static void main(String[] args) {
        Shape[] shapeArray = {
            new Sphere(3.0),
            new Cylinder(2.0, 5.0),
            new Cone(3.0, 4.0)
        };

        for (Shape shape : shapeArray) {
            System.out.println(shape);   // dynamic dispatch picks each subclass's formulas
        }
    }
}
