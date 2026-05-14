package SeleniumProject2.Sauceproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Loginpage3 {
	WebDriver d;

	public Loginpage3(WebDriver d) {
		this.d = d;
		PageFactory.initElements(d, this);
		
	}
	@FindBy(xpath = )
	

}
