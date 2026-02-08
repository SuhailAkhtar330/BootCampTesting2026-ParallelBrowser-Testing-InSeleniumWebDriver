package com.ParallelBrowserTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import org.testng.annotations.Parameters;

import library.Reusability;

public class ParallelTestDemo {

	String urlPath = "https://www.login.hiox.com/login?referrer=easycalculation.com";
	
	WebDriver driver;

	@Parameters({"browserName"})
	@BeforeTest
	public void setUp(String browserName) {
		
		System.out.println("Browser name is: " + browserName);
		
		if (browserName.equalsIgnoreCase("Chrome")) {
			
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			
		} else if (browserName.equalsIgnoreCase("Firefox")) {
			
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			
		} else if (browserName.equalsIgnoreCase("Edge")) {
			
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			
		} else {
			
			System.out.println("Sorry this browser do not support");
			
		}

	}

	@Test
	public void BrowserTest() {

		driver.get("urlPath");
		Reusability.capturedScreenShot(driver, "Step 1. Login to EasyCalculation Application");

		driver.findElement(By.id("log_email")).sendKeys("8748976487");
		driver.findElement(By.id("log_password")).sendKeys("sagarrao");
		driver.findElement(By.xpath("")).click();
		Reusability.capturedScreenShot(driver, "Step 2. Logout of EasyCalculation Application");
		
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
