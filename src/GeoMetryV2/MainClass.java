package GeoMetryV2;

public class MainClass {
    public static void main(String[] args) {

        Circle c1 = new Circle(1.0, 2.0, 3.0);
        Circle c2 = new Circle(4.0, 5.0, 6.0);



        System.out.println("Before swap:");
        System.out.print("c1: ");
        c1.displayInfo();
        System.out.print("c2: ");
        c2.displayInfo();


        Swap(c1, c2);

        System.out.println("After swap:");
        System.out.print("c1: ");
        c1.displayInfo();
        System.out.print("c2: ");
        c2.displayInfo();

    }
    public static void Swap(Circle c1, Circle c2){
        double temp;


        temp = c1.getX();
        c1.setX(c2.getX());
        c2.setX(temp);


        temp = c1.getY();
        c1.setY(c2.getY());
        c2.setY(temp);

        CircleV2 c3 = new CircleV2(new Point(4,5),12);
        System.out.print("c3: ");
        c3.display();
    }
}


