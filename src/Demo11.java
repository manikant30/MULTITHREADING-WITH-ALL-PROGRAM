
//Daemon Thread and User Thread

class Caption extends Thread
{
	@Override
	public void run()
	{
		try
		{
			BattingCoach ba=new BattingCoach();
			BowlingCoach bo=new BowlingCoach();
			ba.setName("Bat");
			bo.setName("Bowl");
			ba.setDaemon(true);
			bo.setDaemon(true);
			ba.start();
			bo.start();
			System.out.println("Caption has enterd the ground");
			sleep(5000);
			System.out.println("Caption will do warm-up");
			sleep(5000);
			System.out.println("Caption will do fielding practise");
			sleep(5000);
			System.out.println("Caption will do batting practise");
			sleep(5000);
			System.out.println("Caption will go to hotel");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

class BattingCoach extends Thread
{
	@Override
	public void run()
	{
		for( ; ; )
		{
			System.out.println("BattingCoach is in the ground");
			try
			{
				sleep(5000);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
}

class BowlingCoach extends Thread
{
	@Override
	public void run()
	{
		for( ; ; )
		{
			System.out.println("BowlingCoach is in the ground");
			try
			{
				sleep(5000);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
}



public class Demo11 {
	public static void main(String[] args)
	{
		Caption c=new Caption();
		c.setName("Cap");
		c.start();
		
	}

}
