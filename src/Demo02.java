
//first method to achieving the multithreading using extends Thread

import java.util.Scanner;

class Demo extends Thread
{
	 @Override
	public void run()
	{
		    System.out.println("Adding Started");
			Scanner scan=new Scanner(System.in);
			System.out.println("Enter the number1");
			int a =scan.nextInt();
			System.out.println("Enter the number2");
			int b = scan.nextInt();
			System.out.println(a+b);
			System.out.println("Adding completed"); 
	}   
}

class Demoo extends Thread
{
	@Override
	 public void run()
	 {
		    System.out.println("Character Printing");
			for(int i=65; i<=69; i++)
			{
				System.out.println((char)i);
				try
				{
					Thread.sleep(3000);
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			}
			System.out.println("Printing char completed");
	 }
}


class Demooo extends Thread
{
	@Override
	 public void run()
	 {
		System.out.println("Number Printing Start");
		for(int i=0; i<=4; i++)
		{
			System.out.println(i);
			try
			{
				Thread.sleep(3000);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		System.out.println("Printing Number completed");
	 }
}



public class Demo02 {
	public static void main(String[] args)
	{
		Demo d1=new Demo();  // create an object of such a class who extend the thread..
		Demoo d2=new Demoo();
		Demooo d3=new Demooo();
		
		d1.start();
		d2.start();
		d3.start();
	}

}
