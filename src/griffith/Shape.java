//SD2 Lab Three
//jiatong yang 3184486
package griffith;

public  class Shape {
    private String shape_name;  //lazy for a name, so as to avoid any conflicts with others.

    public Shape(String name) {  //Constructor function, just a simple setup.
        this.shape_name = name;
        if (name == null || name.isEmpty()) {
            System.out.println("oiiai");
            this.shape_name = "oiiai";  //Assigning a default value
        }
    }

    public String getShapeName() {
        return shape_name;
    }

    public void setShapeName(String new_name) {
        this.shape_name = new_name;
    }

    public double calc_area()  //area calc_area
    {
        return 0;
    }

    public double calc_perimeter() {
        return 0;
    }

    @Override
    public String toString() {
        return "Shape called: "  + shape_name;
    }
}