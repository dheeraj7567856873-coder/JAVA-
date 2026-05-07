interface Shape{
    double calculaterArea();
    double calculaterPerimeter();
}
class Circle implements Shape{
    public double radius;
    public Circle(double radius){
        this.radius=radius;
    }
    public double calculaterArea(){
        return Math.PI *radius*radius;
    }
    public double calculaterPerimeter(){
        return 2*Math.PI*radius;
    }
}
class Rectangle implements Shape{
   public double lenght;
    public double width;
    Rectangle(double lenght,double width){
        this.lenght=lenght;
        this.width=width;
    }
    public double calculaterArea(){
        return (lenght*width);
    }
    public double calculaterPerimeter(){
        return 2*(lenght+width);
    }
}

public class Areainterface {
    public static void main(String[] args) {
        Shape circle=new Circle(5);
        Shape rectangle=new Rectangle(4,6);
        System.out.println("circle");
        System.out.println("area="+circle.calculaterArea());
        System.out.println("perimeter="+circle.calculaterPerimeter());

        System.out.println("\nRectangle");
        System.out.println("area="+rectangle.calculaterArea());
        System.out.println("perimeter="+rectangle.calculaterPerimeter());
    }
    
}
