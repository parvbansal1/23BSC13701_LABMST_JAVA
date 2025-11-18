// Abstract Class and Interface Examples

interface Printable {
    void print();
}

class Report implements Printable {
    public void print() {
        System.out.println("Printing Report...");
    }
}

abstract class Shape {
    abstract double area();

    void display() {
        System.out.println("This is a Shape");
    }
}

class Circle extends Shape {
    int r;

    Circle(int r) {
        this.r = r;
    }

    double area() {
        return 3.14 * r * r;
    }
}

public class abstarct_interface {
    public static void main(String[] args) {
        Printable p = new Report();
        p.print();

        Circle c = new Circle(5);
        c.display();
        System.out.println("Circle Area: " + c.area());
    }
}
