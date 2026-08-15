package module5;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/*
Test Case 1:
Launch   https://www.amazon.in/.
Verify the page url contains "amazon".
This test case should pass.
Test Case 2:
Launch Amazon.
Search for "Laptop".
Intentionally verify that the search box contains "Mobile" instead of "Laptop" using an assertion.
 Retry Failed Test Case Using IRetryAnalyzer 2 times.
 */
public class Assignment_165_Tc1 extends Assignment_165BaseTest {
	@Test(retryAnalyzer=RetryLogic.class)
	public void title()
	{
		System.out.println("Url--->"+driver.getCurrentUrl());
		SoftAssert a1=new SoftAssert();
		a1.assertTrue(driver.getCurrentUrl().contains("amazon"),"sorry wrong title");
		a1.assertAll();
	}
	
}
