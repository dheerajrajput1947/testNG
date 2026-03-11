package test;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day3 {
	@Parameters({ "URL" })
	@Test
	public void webLogInCarLoan(String urlname)
	{
		//Selenium
		System.out.println("weblogincar");
		System.out.println(urlname);
	}
	
	@Test(timeOut=4000)
	public void LogInCarLoan()
	{
		//Appium
		System.out.println("mobilelogincar");
	}
	@Test(enabled=false)
	public void mobileLogOutCarLoan()
	{
		//Appium
		System.out.println("mobilelogOutcar");
	}
	
	
	@BeforeSuite
	public void bfSuite()
	{
		System.out.println("I am before suite");
	}
	@Test(dependsOnMethods= {"webLogInCarLoan","LogInCarLoan"})
	public void LogInAPICarLoan()
	{
		//Rest Assured
		System.out.println("loginapicar");
	}
}
