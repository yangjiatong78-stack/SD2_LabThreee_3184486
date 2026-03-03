//SD2 Lab Three
//jiatong yang 3184486
package griffith;

public  class Circle extends griffith.Shape {
    private double rad;

    public Circle(String name, double radius) {
        super(name);
        if (radius < 0) {
            System.out.println("oiiai");
            this.rad = 0;
        } else {
            this.rad = radius;
        }
    }

    public double getRad() {
        return rad;
    }

    @Override
    public double calc_area() {
//forst stub
//themreturn Math.PI * rad * rad;
        return Math.PI * rad * rad;  // import Math
    }

    @Override
    public double calc_perimeter() {
//return 2 * Math.PI * rad;
        return 2 * Math.PI * rad;
    }

    @Override
    public String toString() {
        return super.toString() + ", it's a circle with rad=" + rad;
    }
}