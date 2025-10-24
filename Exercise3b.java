public class Exercise3b {
    private double length;
    private double width;

    
    public Exercise3b() {
        length = 1.0;
        width = 1.0;
    }

    
    public void setLength(double l) {
        if (l > 0.0 && l < 20.0)
            length = l;
        else
            System.out.println("Invalid length! Must be >0.0 and <20.0");
    }

    public void setWidth(double w) {
        if (w > 0.0 && w < 20.0)
            width = w;
        else
            System.out.println("Invalid width! Must be >0.0 and <20.0");
    }

    
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    
    public double area() {
        return length * width;
    }

    
    public double perimeter() {
        return 2 * (length + width);
    }

    // Main method
    public static void main(String[] args) {
        Exercise3b r = new Exercise3b();
        r.setLength(5.5);
        r.setWidth(4.2);

        System.out.println("Length: " + r.getLength());
        System.out.println("Width: " + r.getWidth());
        System.out.println("Area: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());
    }
}
