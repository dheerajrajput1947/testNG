package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day4 {
	
	@Parameters({ "URL" })
	@BeforeClass
	public void bfClass(String urlname) {
		System.out.println("This will execute before any methods of class");
		System.out.println(urlname);
	}

	@AfterClass
	public void afClass() {
		System.out.println("This will execute after any methods of class");
	}

	@AfterSuite
	public void afSuite() {
		System.out.println("i am the super last");
	}

	@BeforeMethod
	public void bfMethods() {
		System.out.println("I am the before method");
	}

	@Test
	public void webLogInHomeLoan() {
		// Selenium
		System.out.println("webloginhome");
	}

	@Test(groups = { "Smoke" })
	public void mobileLogInCarLoan() {
		// Appium
		System.out.println("mobileloginhome");
	}

	@Test
	public void LogInAPICarLoan() {
		// Rest Assured
		System.out.println("loginapihome");
	}
}
