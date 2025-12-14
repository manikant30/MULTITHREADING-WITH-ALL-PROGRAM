


//Deadlock synchronized
class Warriorr extends Thread
{
	String res1 = "Brahmastra";
	String res2 = "Sarpastra";
	String res3 = "pashupatstra";

	@Override
	public void run() 
	{
		String name=getName();
		if(name.equals("Arjuna"))
		{
			arjuna();
		}
		else
		{
			karna();
		}

	}

	public void arjuna()
	{
		try
		{
			Thread.sleep(5000);
			synchronized (res1) //synchronized block
			{
				System.out.println("Arjuna acquired " + res1);
				Thread.sleep(5000);
				synchronized (res2)  //synchronized block
				{
					System.out.println("Arjuna acquired " + res2);
					Thread.sleep(5000);
					synchronized (res3) //synchronized block
					{
						System.out.println("Arjuna acquired " + res3);
					}
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}
	
	
	
	public void karna()
	{
		try
		{
			Thread.sleep(5000);
			synchronized (res3) //synchronized block
			{
				System.out.println("karna acquired " + res3);
				Thread.sleep(5000);
				synchronized (res2)  //synchronized block
				{
					System.out.println("karna acquired " + res2);
					Thread.sleep(5000);
					synchronized (res1) //synchronized block
					{
						System.out.println("karna acquired " + res1 );
					}
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}

public class Demo08 {
	public static void main(String[] args) {
		
		Warriorr w1=new Warriorr();
		Warriorr w2=new Warriorr();
		
		w1.setName("Arjuna");  //thread-0 name change to Arjuna
		w2.setName("Karna");   //thread-1 name change to Karna
		
		w1.start();  //call to run method
		w2.start();  //call to run method

	}

}
