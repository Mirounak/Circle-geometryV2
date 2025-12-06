package GeoMetryV2;

public class CircleV2 {
    private Point Center;
    private double r;
    public CircleV2(Point Center, double r){
        this.Center=Center;
        this.r=r;
    }
    public Point getCenter(){
        return this.Center;
    }
    public void setCenter(Point Center){
        this.Center=Center;
    }

    public double getR(){
        return this.r;
    }
    public void setR(double r) {
        this.r = r;
    }
    public void ShiftingCord(double dx, double dy){
        Center.setX(Center.getX()+dx);
        Center.setY(Center.getY()+dy);
    }
    public void setCenter (Point c, double r){
        this.Center = c;
        this.r = r;
    }
    public void display() {
        System.out.println("X = " + Center.getX() + " Y = " + Center.getY() + " R = " + r);
    }
}

