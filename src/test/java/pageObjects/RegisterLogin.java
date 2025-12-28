package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterLogin extends BasePage {

	public RegisterLogin(WebDriver driver) {
		super(driver);
	}

	// locators
	// WebElement Banner1 = driver.findElement(By.xpath("//h2[text()='Login to your
	// account']"));
	// WebElement Banner2 = driver.findElement(By.xpath("//h2[text()='New User
	// Signup!']"));
	// WebElement Name = driver.findElement(By.xpath("//input[@name='name']"));
	WebElement Email = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
	// WebElement EmailExists = driver.findElement(By.xpath("//*[text()='Email Address already exist!']"));
	@FindBy(xpath = "//button[@data-qa='signup-button']")
	WebElement Signup;
	@FindBy(xpath = "//input[@name='name']")
	WebElement Name;

	/*
	 * @FindBy(xpath="//input[@data-qa='signup-email']") WebElement Email;
	 */
	// methods
	public void typeName(String s) {
		Name.sendKeys(s);
	}

	public void typeEmail(String s) {
		Email.sendKeys(s);
	}

	public boolean mailExists() {
	try { 
	
	WebElement EmailExists = driver.findElement(By.xpath("//*[text()='Email Address already exist!']"));
	return EmailExists.isDisplayed();
	}
	catch(Exception e){
	return false;	
	}
	}

	

	public void clickSignUp() {
	Signup.click();
	}
	/*
	 * public boolean pageConfirm() { boolean b=false; b = Banner1.isDisplayed() &&
	 * Banner2.isDisplayed(); return b; }
	 */
}
