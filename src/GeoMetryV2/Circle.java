package GeoMetryV2;

public class Circle {
    private double x;
    private double y;
    private double r;

    public Circle(double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    public Circle() {
        this(0.0, 0.0, 1.0);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getR() { return r; }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setR(double r) { this.r = r; }

    public void setCenter(double x, double y) { this.x = x; this.y = y; }

    public double calculateArea() { return Math.PI * r * r; }
    public double calculatePerimeter() { return 2 * Math.PI * r; }

    public void displayInfo() {
        System.out.println("X = " + x + " Y = " + y + " R = " + r +
                " Area = " + calculateArea() + " Perimeter = " + calculatePerimeter());
    }
}
