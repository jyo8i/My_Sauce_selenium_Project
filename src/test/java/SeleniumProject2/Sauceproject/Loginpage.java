package SeleniumProject2.Sauceproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver d;

	public Loginpage(WebDriver d) {
		this.d = d;
		PageFactory.initElements(d, this);
	}
	@FindBy(id="user-name")
	WebElement userName;
	@FindBy(id="password")
	WebElement Password;
	@FindBy(xpath = "//input[@id='login-button']")
	WebElement loginbtm;
	public void enterusername() {
		userName.sendKeys("standard_user");
	}
	public void enterpassword() {
		Password.sendKeys("secret_sauce");
	}
	public void clickloginbtn() {
		loginbtm.click();
	}

}
