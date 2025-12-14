//first time achieve the synchronized

class BathRoom
{
	synchronized public void use() //one time only one thread execute
	{
		Thread t=Thread.currentThread();
		String name=t.getName();
		try
		{
			System.out.println(name+" has entered the BathRoom");
			Thread.sleep(5000);
			System.out.println(name+" is using the BathRoom");
			Thread.sleep(5000);
			System.out.println(name+" has exited from BathRoom");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}


class Boy extends Thread
{
	BathRoom ba;  // BathRoom ba; is instance variable this is belongs to Boy class
	public Boy(BathRoom ba)
	{
		this.ba=ba;
		
	}
	@Override
	public void run()
	{
		ba.use();
	}
}


class Girl extends Thread
{
	BathRoom ba; // BathRoom ba; is instance variable this is belongs to Girl class
	public Girl(BathRoom ba)
	{
		this.ba=ba;
		
	}
	@Override
	public void run()
	{
		ba.use();
	}
}

class Others extends Thread
{
	BathRoom ba;  // BathRoom ba; is instance variable this is belongs to Others class
	public Others(BathRoom ba)
	{
		this.ba=ba;
		
	}
	@Override
	public void run()
	{
		ba.use();
	}
}




public class Demo06 {
	public static void main(String[] args) 
	{
		BathRoom ba=new BathRoom();
		
		Boy b=new Boy(ba);
		b.setName("BOY"); //name change thread-0 to BOY
		Girl g=new Girl(ba);
		g.setName("GIRL");
		Others o=new Others(ba);
		o.setName("OTHERS");
		
		b.start();//go to the run
		g.start();
		o.start();
		
	}

}
