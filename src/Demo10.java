
//producer consumer problem solution with the help of syncronized and notify() and wait()


class Queuee
{
	private int data;
	boolean dataIsPresent=false;
	
	public synchronized void setData(int data)
	{
		if(dataIsPresent==false)
		{
			this.data=data;
			System.out.println("Producer has produce value "+data);
			dataIsPresent=true;
			notify();
		}
		else
		{
			try
			{
				wait();
			}
			catch(Exception e)
			{
				e.printStackTrace();
				//System.out.println("some problem");
			}
		}
	}
	
	
	public synchronized void getData()
	{
		if(dataIsPresent==true)
		{
			System.out.println("Consumer consume the value "+data);
			dataIsPresent=false;
			notify();
		}
		else
		{
			try
			{
				wait();
			}
			catch(Exception e)
			{
				e.printStackTrace();
				//System.out.println("some problem");
			}
		}
	}
	
}


class producerr extends Thread
{
	Queuee q;
	public producerr(Queuee q)
	{
		this.q=q;
	}
	
	
	public void run()
	{
		int i=1;
		for( ; ; )
		{
			q.setData(i++);
		}
	}
}


class consumerr extends Thread
{
	Queuee q;
	public consumerr(Queuee q)
	{
		this.q=q;
	}
	
	
	public void run()
	{
		for( ; ; )
		{
			q.getData();
		}
	}
}



public class Demo10
{
	public static void main(String[] args)
	{
		Queuee q=new Queuee();
		
		producerr p=new producerr(q);
		p.setName("Producer");
		
		consumerr c=new consumerr(q);
		c.setName("Consumer");
		
		p.start();
		c.start();	
		
	}
}
