package SeleniumProject2.Sauceproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
@Test
public class TestNGDemo {
	public void verifypage() {
		WebDriverManager.chromedriver().setup();
		WebDriver d=new ChromeDriver();
	d.get("https://www.google.com/");
		String expectedTitle="Google";
		String ActualTitle=d.getTitle();
		Assert.assertEquals(ActualTitle,expectedTitle);
		d.quit();
	}

}
