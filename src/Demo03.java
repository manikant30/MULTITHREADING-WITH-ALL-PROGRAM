


//Second method to achieving the multithreading using implements Runnable

import java.util.Scanner;

class One implements Runnable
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


class Two implements Runnable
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



class Three implements Runnable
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



public class Demo03 {
	public static void main(String[] args)
	{
		One d1=new One(); 
		Two d2=new Two();
		Three d3=new Three();
		
		Thread t1= new Thread(d1);  // create the thread object directly
		Thread t2= new Thread(d2);
		Thread t3= new Thread(d3);
		
		t1.start(); // we call the start to go to the run() methods.
		t2.start();
		t3.start();
	}

}
