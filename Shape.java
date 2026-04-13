package week5workshop;

public abstract class Shape {
  abstract void calculateArea();
 abstract void calculatePerimeter();
}
class Quadrilateral extends Shape{
	double length;
	double breadth;
	
Quadrilateral (double length , double breadth){
		this.length = length;
		this.breadth = breadth;
	}
	 void calculateArea() {
	        double area = length * breadth;
	        System.out.println("Area: " + area);
	    }
	 void calculatePerimeter() {
	        double perimeter = 2 * (length + breadth);
	        System.out.println("Perimeter: " + perimeter);
	    }
}
 class Main{
	public static void main (String[] args) {
		Quadrilateral q = new Quadrilateral(7,9);

        q.calculateArea();
        q.calculatePerimeter();
	}
}