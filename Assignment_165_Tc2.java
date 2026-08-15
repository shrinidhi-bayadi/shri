package module5;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/*
Test Case 1:
Launch Amazon.
Verify the page url contains "amazon".
This test case should pass.
Test Case 2:
Launch Amazon.
Search for "Laptop".
Intentionally verify that the search box contains "Mobile" instead of "Laptop" using an assertion.
 Retry Failed Test Case Using IRetryAnalyzer 2 times.
 */
public class Assignment_165_Tc2 extends Assignment_165BaseTest {
	@Test(retryAnalyzer=RetryLogic.class)
	public void search()
	{
	WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
	search.sendKeys("Laptop"+Keys.ENTER);
		SoftAssert a1=new SoftAssert();
		a1.assertEquals(search.getText(),"mobile","sorry search assertion failed");
		a1.assertAll();
	}
	
}
