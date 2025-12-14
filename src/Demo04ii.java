
class Alpha1 extends Thread
{
	@Override
	public void run()
	{
		try
		{
			System.out.println(getName()+" started to execute");
			sleep(3000);
			System.out.println(getName()+" is executing");
			sleep(3000);
			System.out.println(getName()+" is executing");
			sleep(3000);
			System.out.println(getName()+" is executing");
			sleep(3000);
			System.out.println(getName()+" completed the execution");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

class Beta extends Thread
{
	@Override
	public void run()
	{
		try
		{
			System.out.println(getName()+" started to execute");
			sleep(3000);
			System.out.println(getName()+" is executing");
			sleep(3000);
			System.out.println(getName()+" is executing");
			sleep(3000);
			System.out.println(getName()+" is executing");
			sleep(3000);
			System.out.println(getName()+" completed the execution");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

public class Demo04ii {
	public static void main(String[] args) throws Exception
	{
		System.out.println("Main thread started to execute ");
		Alpha1 a=new Alpha1();
		Beta b=new Beta();
		a.start();
		a.join();  
		System.out.println(a.isAlive());
		b.start();
		b.join();
		System.out.println(a.isAlive());
		System.out.println("Main thread completed the execution ");
	}

}
