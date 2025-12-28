package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountDeletePage extends BasePage{

	public AccountDeletePage(WebDriver driver) {
		super(driver);
	}
	//Methods
	public boolean verifyPage() {
		try {
			WebElement succss= driver.findElement(By.xpath("//b[text()='Account Deleted!']"));
			return succss.isDisplayed();
			
		}
		catch(Exception e) {
			return false;
		}
	}
	public void clickContinue()
	{
	WebElement conti= driver.findElement(By.xpath("//a[@data-qa='continue-button']"));
	conti.click();	
	}
}
