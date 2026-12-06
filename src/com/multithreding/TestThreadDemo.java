package com.multithreding;

public class TestThreadDemo extends Thread {

	@Override

	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println("run : " + Thread.currentThread().getName() + " ->" + i);
			//Thread.yield();
			try {
	
			Thread.sleep(1000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		TestThreadDemo t = new TestThreadDemo();
		t.start();
		for (int i = 0; i <= 5; i++) {
			System.out.println("run : " + Thread.currentThread().getName() + " ->" + i);
		}
		System.out.println("main method ended");

	}

}
