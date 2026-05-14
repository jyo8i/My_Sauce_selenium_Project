package SeleniumProject2.Sauceproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NewTest {
  @Test
  public void f() {
	  WebDriverManager.chromedriver().setup();
		WebDriver d=new ChromeDriver();
	d.get("https://www.google.com/");
		String expectedTitle="Google";
		String ActualTitle=d.getTitle();
		Assert.assertEquals(ActualTitle,expectedTitle);
		d.quit();
 
  }
}
