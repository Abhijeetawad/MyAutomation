package iTestNG;

import org.testng.annotations.Test;

public class Priority {
		
		@Test(priority=-1,dependsOnMethods="DTest")
		public void ATest() {
			System.out.println("ATest method");	
		}
		
		@Test(priority=1, invocationCount=3, enabled=false)
		public void BTest() {
			System.out.println("BTest method");	
		}
		
		@Test(priority=2)
		public void CTest() {
			System.out.println("CTest method");	
		}
		
		@Test(timeOut=1000)
		public void DTest() throws InterruptedException {
			Thread.sleep(2000);
			System.out.println("DTest method");	
		
	}

}
