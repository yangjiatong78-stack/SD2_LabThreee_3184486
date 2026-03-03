//SD2 Lab Three
//jiatong yang 3184486
package griffith;

public  class RightAngledTriangle extends Shape {

    private double leg1;  //first leg
    private double leg2;  //second

    public RightAngledTriangle(String nm, double x, double y) {
        super(nm);

        leg1 = x;
        if (leg1 < 0) {
            System.out.println("oiiai");
            leg1 = 0;
        }

        leg2 = y;
        if (leg2 < 0) {
            System.out.println("oiiai");
            leg2 = 0;
        }

        if (leg1 == 0 && leg2 == 0) {
            System.out.println("NOOOO");
        }
    }

    @Override
    public double calc_area() {
//Area = (base × height) / 2
        double tmp = leg1 * leg2;
        tmp = tmp / 2;
        return tmp;
    }

    @Override
    public double calc_perimeter() {
//The perimeter = two legs + the hypotenuse.
        double Hypotenuse = Math.hypot(leg1, leg2);

        double totallength = leg1 + leg2 + Hypotenuse;

        if (totallength < 0) {
            System.out.println("oiiai");
            return 0;
        }

        return totallength;
    }

    @Override
    public String toString() {
        String s = super.toString();
        s = s + "oiiiiai";
        return s;
    }
}
