package com.hoteltest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
public static WebDriver driver;

	
	@BeforeSuite
	public void setUp() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationintesting.online/");
		System.out.println("Website is opened...");
		System.out.println("Website Title:"+driver.getTitle());
	}
	@AfterSuite
	public void close() {
		if(driver!=null) {
			driver.quit();
			System.out.println("Browser closed");
		}
	}
}