//SD2 Lab Three
//jiatong yang 3184486
package griffith;

public  class Rhombus extends Shape {
    private double side_len;
    private double ang_deg;

    public Rhombus(String name, double side, double angle) {
        super(name);
        this.side_len = side > 0 ? side : 0;
        this.ang_deg = angle;
        if (angle <= 0 || angle >= 180) {
            System.out.println("oiiai");
        }
    }

    @Override
    public double calc_area() {
        double rad_ang = ang_deg * Math.PI / 180;
        return side_len * side_len * Math.sin(rad_ang);
    }

    @Override
    public double calc_perimeter() {
        return 4 * side_len;
    }

    @Override
    public String toString() {
        return super.toString() + "oiiiai";
    }
}