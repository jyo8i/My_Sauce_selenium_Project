package SeleniumProject2.Sauceproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Addtocart  {
    WebDriver d;
    WebDriverWait wait;

    public Addtocart(WebDriver d) {
        this.d = d;
        PageFactory.initElements(d, this);
        wait = new WebDriverWait(d, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Backpack']")
    WebElement productname;

    // For Product Details Page
    @FindBy(id = "add-to-cart")
    WebElement addtocart;

    public void clickproduct() {
        wait.until(ExpectedConditions.elementToBeClickable(productname)).click();
    }

    public void clickaddtocart() {
        wait.until(ExpectedConditions.elementToBeClickable(addtocart)).click();
    }
}