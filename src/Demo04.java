
class Alpha extends Thread
{
	@Override
	public void run()
	{
		setName("manikant");
		setPriority(8);
		Thread t=currentThread();
		System.out.println(t);
	}
}




public class Demo04 {
	public static void main(String[] args) {

      Alpha a= new Alpha();
      a.start();
	}

}
