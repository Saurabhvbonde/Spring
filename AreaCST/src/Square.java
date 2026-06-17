import java.util.Scanner;

public class Square implements Shape {

	private int side=0;
	private int area=0;
	
	@Override
	public void getData() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the side");
		 side=sc.nextInt();

	}

	@Override
	public void calculateArea() {
		area=side*side;
		System.out.println("Area of square is :"+area);

	}

}
