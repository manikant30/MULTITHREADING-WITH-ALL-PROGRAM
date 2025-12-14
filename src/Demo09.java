
//Producer Consumer problem

class Queue
{
	private int data;
	
	public void setData(int data)
	{
	    this.data=data;
		System.out.println("Producer has produce value "+data);
	}
	
	public void getData()
	{
	    System.out.println("Consumer consume the value "+data);
	}
	
}

class producer extends Thread
{
	Queue q;
	public producer(Queue q)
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

class consumer extends Thread
{
	Queue q;
	public consumer(Queue q)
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



public class Demo09
{
	public static void main(String[] args)
	{
		Queue q=new Queue();
		
		producer p=new producer(q);
		p.setName("Producer");
		
		consumer c=new consumer(q);
		c.setName("Consumer");
		
		p.start();
		c.start();	
		
	}
}
