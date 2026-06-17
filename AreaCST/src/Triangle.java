import java.util.Scanner;

public class Triangle implements Shape {

	private float area=0;
	private int b=0;
	private int h=0;
	
	@Override
	public void getData() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the base");
		b=sc.nextInt();
		System.out.println("Enter the height");
	    h=sc.nextInt();
		
	}

	@Override
	public void calculateArea() {
		area=(float) (0.5*b*h);
		System.out.println("Area of Triangle is :"+area);

	}

}
