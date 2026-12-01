public class Circle extends Shape{
    private double radius;

    Circle(){
        this.radius = 10.0;
    }

    Circle(double r){
        this.radius = r;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
    }

    @Override
    void draw() {
        IO.println("Draw method of Circle class called");
    }

    @Override
    void calculateArea() {
        IO.println("Area of circle is : " + 3.14 * radius * radius);
    }

    @Override
    void calculatePerimeter() {
        IO.println("Perimeter of circle is  : " + 2 * 3.14 * radius);
    }
}
