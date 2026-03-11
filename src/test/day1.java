package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class day1 {

	@AfterTest
	public void lastExecution()
	{
		System.out.println("I will execute last");
	}
	
	@Test
	public void demo()
	{
		System.out.println("Hello");
	}

	@Test
	public void secondTest()
	{
		System.out.println("Bye");
	}
	

}
