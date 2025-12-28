package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedSuccessPage extends BasePage{

	public AccountCreatedSuccessPage(WebDriver driver) {
		super(driver);
	}
//locators
@FindBy(xpath = "//a[@data-qa='continue-button']")
WebElement conti;
//Methods
public boolean verifyPage() {
	try {
		WebElement succss= driver.findElement(By.xpath("//b[text()='Account Created!']"));
		return succss.isDisplayed();
		
	}
	catch(Exception e) {
		return false;
	}
}
public void clickContinue()
{
conti.click();	
}
}
