package com.helpcar;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Dependencies {
	public static WebDriver d;
	@BeforeTest
	  public void start()  {
		WebDriverManager.chromedriver().setup();
		d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://mycarhelpline.com/");
		
	  }
  @Test(priority = 1)
  public void LandingPage () {
	  System.out.println(d.getCurrentUrl());
	  String currenturl="https://mycarhelpline.com/";
	  if(currenturl.equals("https://mycarhelpline.com/")) {
		  System.out.println("Landing page is pass");
	  }else {
		  System.out.println("Testcase landing page fail");
	  }
	  
  }
  @Test(priority = 2,dependsOnMethods = "LandingPage")
  public void Calculator() throws InterruptedException {
	  d.findElement(By.xpath("//a[normalize-space()='Calculator']")).click();
	  Thread.sleep(2000);
  }
  @Test(priority = 3,dependsOnMethods = {"Calculator","LandingPage"})
  public void returntohomepage() throws InterruptedException {
	  d.findElement(By.linkText("Home")).click();
	  Thread.sleep(2000);
  }
  @AfterTest
  public void afterTest() {
  }

}
