public class Rectangle extends Shape{

    private int length;
    private int  breadth;

    Rectangle(){
        this.length = 10;
        this.breadth = 20;
    }

    Rectangle(int l, int b){
        this.length = l;
        this.breadth = b;
    }

    @Override
    void displayDetails() {
        super.displayDetails();

        IO.println("Rectangle display method called : " +
                "\n length is  : " + length +
                "\n breadth is  : " + breadth);
    }

    @Override
    void draw() {
        IO.println("Draw method of Rectangle class is called");
    }

    @Override
    void calculateArea() {
        IO.println("Area of Rectangle is  : " + length * breadth);
    }

    @Override
    void calculatePerimeter() {
        IO.println("perimeter is : " + 2 * (length + breadth));
    }
}
