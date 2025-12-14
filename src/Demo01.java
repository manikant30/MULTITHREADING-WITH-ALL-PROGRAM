import java.util.Scanner;

public class Demo01 {

	public static void main(String[] args) throws Exception
	{    
		//Add
		System.out.println("Adding Started");
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the number1");
		int a =scan.nextInt();
		System.out.println("Enter the number2");
		int b = scan.nextInt();
		System.out.println(a+b);
		System.out.println("Adding completed");
		
		
		//char
		System.out.println("Character Printing");
		for(int i=65; i<=69; i++)
		{
			System.out.println((char)i);
			Thread.sleep(3000);
		}
		System.out.println("Printing char completed");
		
		
		//Number
		System.out.println("Number Printing Start");
		for(int i=0; i<=4; i++)
		{
			System.out.println(i);
			Thread.sleep(3000);
		}
		System.out.println("Printing Number completed");
			
	}
}
