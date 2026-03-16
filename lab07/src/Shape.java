
class Triangle extends Shape{
    int base;
    int Perpendicular;
    double TriangleArea;

    Triangle(int base,int Perpendicular){
        this.base = base;
        this.Perpendicular = Perpendicular;
    }

    @Override
    void calArea() {
        TriangleArea = 0.5 * base * Perpendicular;
        System.out.println("The area of triangle is: "+TriangleArea);
    }
}
class Rectangle extends Shape{
    double RectangleArea;
    int length;
    int width;

    Rectangle(int length,int width){
        this.length = length;
        this.width = width;
    }

    @Override
    void calArea() {
        RectangleArea = length * width;
        System.out.println("The area of rectangle is:"+RectangleArea);
    }
}
class Circle extends Shape{
    double CircleArea;
    int radius;
    final double pie = 3.142;
    @Override
    void calArea(){
        CircleArea  = pie * radius * radius;
        System.out.println("The area of circle is:"+CircleArea);

    }
    Circle(int radius){

         this.radius = radius;
    }

}


public class Shape {

    void calArea(){

    }
    Shape(){

    }
    public static void main(String[] args){
    Shape circle = new Circle(6);
    Shape rectangle = new Rectangle(3,8);
    Shape triangle = new Triangle(4,7);

         circle.calArea();   //   calls circle cal area method
         rectangle.calArea();   // calls rectangle area method
         triangle.calArea();    //  calls triangle area method
    }
}
