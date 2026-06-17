import java.util.Scanner;

public class Circle implements Shape {
		
	private float r=0;
	private double area=0;
	
	@Override
	public void getData() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the radius of circle");
		 r=sc.nextFloat();

	}

	@Override
	public void calculateArea() {
		area=3.14*r*r;
		System.out.println("Area of Circle is :"+area);
	}

}
