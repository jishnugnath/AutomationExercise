package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoggedInHomePage extends BasePage{

	public LoggedInHomePage(WebDriver driver) {
		super(driver);
	}
	//Locators
	@FindBy(xpath = "//a[text()=' Logged in as ']")
	WebElement loggedinas;
	@FindBy(xpath = "//ul[@class='nav navbar-nav']//li[10]//a//b")
	WebElement username;
	@FindBy(xpath = "//a[text()=' Delete Account']")
	WebElement delete;
	@FindBy(xpath = "//a[text()=' Logout']")
	WebElement logout;
	//Methods
	public boolean verifyPage() {
		try {
			WebElement logout= driver.findElement(By.xpath("//a[text()=' Logout']"));
			return logout.isDisplayed();
			
		}
		catch(Exception e) {
			return false;
		}
	}
	public String getUsername()
	{
		return username.getText();
	}
	public void deleteAccount()
	{
		delete.click();
	}
	public void clicklogOut()
	{
		logout.click();
	}

}
