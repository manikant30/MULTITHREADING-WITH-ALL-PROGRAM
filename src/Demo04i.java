
public class Demo04i {
	public static void main(String[] args)
	{
		Thread t=Thread.currentThread();
		t.setName("manikant");
		t.setPriority(7);
		System.out.println(t);
	}

}
