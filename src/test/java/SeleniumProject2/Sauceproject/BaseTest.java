package SeleniumProject2.Sauceproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.saucedemo.com/");
		Loginpage l=new Loginpage(d);
		l.enterusername();
		l.enterpassword();
		l.clickloginbtn();
		Addtocart a=new Addtocart(d);
		a.clickproduct();
		a.clickaddtocart();

	}

}
