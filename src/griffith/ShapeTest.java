package griffith;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ShapeTest {

    private static final double eps = 0.1;

    private Circle my_circle;
    private Rhombus my_rhomb;
    private RightAngledTriangle my_tri;

    @BeforeEach
    void setup() {
        my_circle = new Circle("CircleOne", 5.0);     //Name + Radius
        my_rhomb  = new Rhombus("RhombOne", 4.0, 60.0);   //Name + side length + angle
        my_tri    = new RightAngledTriangle("TriOne", 3.0, 4.0);  //Name + Two legs
    }

    @Test
    void testCircleArea() {
        // π * 5² ≈ 78.5398
        double expected = Math.PI * 25;
        assertEquals(expected, my_circle.calc_area(), eps, "Circle area wrong");
        assertTrue(my_circle.calc_area() > 0, "Area should be positive");
    }

    @Test
    void testCirclePerimeter() {
        // 2 * π * 5 ≈ 31.4159
        double expected = 2 * Math.PI * 5;
        assertEquals(expected, my_circle.calc_perimeter(), eps, "Circle perimeter wrong");
    }

    @Test
    void testCircleToString() {
        String expected = "Shape called: CircleOne, it's a circle with rad=5.0";
        assertEquals(expected, my_circle.toString(), "toString not matching");
    }

    @Test
    void testRhombusArea() {
        // 4*4*sin(60°) = 16 * (√3/2) ≈ 13.8564
        double expected = 16 * Math.sin(Math.toRadians(60));
        assertEquals(expected, my_rhomb.calc_area(), eps, "Rhombus area wrong");
    }

    @Test
    void testTriangleArea() {
        // 3*4/2 = 6.0
        assertEquals(6.0, my_tri.calc_area(), eps, "Triangle area wrong");
    }

    @Test
    void testAllShapesTogether() {
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle("C1", 5.0));
        shapes.add(new Circle("C2", 2.0));
        shapes.add(new Rhombus("R1", 4.0, 90.0));   // Square shape, area of 16.
        shapes.add(new Rhombus("R2", 5.0, 60.0));
        shapes.add(new RightAngledTriangle("T1", 3.0, 4.0));
        shapes.add(new RightAngledTriangle("T2", 5.0, 12.0));  // 5-12-13三角

        for (Shape s : shapes) {
            double area = s.calc_area();
            double perimeter = s.calc_perimeter();

            assertTrue(area >= 0, "Negative area? " + s);
            assertTrue(perimeter > 0, "Zero or negative perimeter? " + s);

            System.out.println(s + " -> area: " + area + ", perim: " + perimeter);
        }
    }
}