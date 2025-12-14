
//using single run() method to achieve multithreading 

import java.util.Scanner;

class SingleRun extends Thread {
	@Override
	public void run() {
		String name = getName();

		if (name.equals("ADD")) {
			adding();
		} else if (name.equals("CHAR")) {
			printChars();
		} else {
			printNums();
		}
	}

	public void adding() {
		System.out.println("Adding Started");
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number1");
		int a = scan.nextInt();
		System.out.println("Enter the number2");
		int b = scan.nextInt();
		System.out.println(a + b);
		System.out.println("Adding completed");
	}

	public void printChars() {
		System.out.println("Character Printing");
		for (int i = 65; i <= 69; i++) {
			System.out.println((char) i);
			try {
				Thread.sleep(3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("Printing char completed");
	}

	public void printNums() {
		System.out.println("Number Printing Start");
		for (int i = 0; i <= 4; i++) {
			System.out.println(i);
			try {
				Thread.sleep(3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("Printing Number completed");
	}

}

public class Demo05 {

	public static void main(String[] args) {
		SingleRun a = new SingleRun();
		SingleRun pc = new SingleRun();
		SingleRun pn = new SingleRun();

		a.setName("ADD"); // change stack name thread-0 to ADD using -> a.setName("ADD");
		pc.setName("CHAR");
		pn.setName("NUM");

		a.start();
		pc.start();
		pn.start();

	}

}
