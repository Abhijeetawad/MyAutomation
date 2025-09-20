package iTestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class aSampleTest {
	
	@Test
	public void Test1() {
		System.out.println("Test1 method");	
	}
	
	@Test
	public void Test2() {
		System.out.println("Test2 method");	
	}
	
	@BeforeClass
	public void BeforeClass() {
		System.out.println("BeforeClass");	
	}
	@AfterClass
	public void AfterClass() {
		System.out.println("AfterClass");	
	}
	@BeforeMethod
	public void BeforeMethod() {
		System.out.println("BeforeMethod");	
	}
	@AfterMethod
	public void AfterMethod() {
		System.out.println("AfterMethod");	
	}
	@BeforeTest
	public void BeforeTest() {
		System.out.println("BeforeTest");	
	}
	
	@AfterTest
	public void AfterTest() {
		System.out.println("AfterTest");	
	}

}
