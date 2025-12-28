package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AccountInfoReg extends BasePage {

	public AccountInfoReg(WebDriver driver) {
		super(driver);
	}

//locators
@FindBy(xpath = "//input[@id='id_gender1']")
WebElement gender1;
@FindBy(xpath = "//input[@id='id_gender2']")
WebElement gender2;
@FindBy(xpath = "//input[@id='name']")
WebElement name;
@FindBy(xpath = "//input[@id='email']")
WebElement email;
@FindBy(xpath = "//input[@id='password']")
WebElement password;
@FindBy(xpath = "//input[@id='first_name']")
WebElement firstname;
@FindBy(xpath = "//input[@id='last_name']")
WebElement lastname;
@FindBy(xpath = "//input[@id='company']")
WebElement company;
@FindBy(xpath = "//input[@id='address1']")
WebElement address1;
@FindBy(xpath = "//input[@id='address2']")
WebElement address2;
@FindBy(xpath = "//input[@id='state']")
WebElement state;
@FindBy(xpath = "//input[@id='city']")
WebElement city;
@FindBy(xpath = "//input[@id='zipcode']")
WebElement zipcode;
@FindBy(xpath = "//input[@id='mobile_number']")
WebElement mobile_number;
@FindBy(xpath = "//select[@id='days']")
WebElement dd;
@FindBy(xpath = "//select[@id='months']")
WebElement month;
@FindBy(xpath = "//select[@id='years']")
WebElement yyyy;
@FindBy(xpath = "//select[@id='country']")
WebElement country;
@FindBy(xpath = "//button[@data-qa='create-account']")
WebElement createaccount;
@FindBy(xpath = "//input[@id='newsletter']")
WebElement checkbox1;
@FindBy(xpath = "//input[@id='optin']")
WebElement checkbox2;

//Methods
	public boolean verifypage() {
		try {
			WebElement banner = driver.findElement(By.xpath("//b[text()=\"Enter Account Information\"]"));
			return banner.isDisplayed();
		} catch (Exception e) {
			return false;
		}

	}
	public void Selecttitle(String gender)
	{
		if(gender=="Mr." || gender=="Mr")
		{
			gender1.click();
		}
		else if(gender=="Mrs." || gender=="Mrs")
		{
			gender1.click();
		}
	
	}
	public void enterName(String name)
	{
		this.name.sendKeys(name);
	}
	public void enterEmail(String email)
	{
		this.email.sendKeys(email);
	}
	public void enterPassword(String password)
	{
		this.password.sendKeys(password);
	}
	public void selectDOB(String dd,String month, String yyyy)
	{
		Select testdd= new Select(this.dd);
		testdd.selectByVisibleText(dd);
		Select testMonth= new Select(this.month);
		testMonth.selectByVisibleText(month);
		Select testyyyy= new Select(this.yyyy);
		testyyyy.selectByVisibleText(yyyy);
		
	}
	public void scrolltoPW()
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", password);

	}
	public void scrolltoCheck()
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox1);

	}
	public void scrolltoAddress1()
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", address1);

	}
	public void scrolltoCreateAccount()
	{
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createaccount);
	}
	public void selectcheckBox1()
	{   try {
		this.checkbox1.click();
	}
	catch(ElementClickInterceptedException e)
	{
		switchTab();
		this.checkbox1.click();
	}
	}
	public void selectcheckBox2()
	{
		this.checkbox2.click();
	}
	public void enterFN(String fn)
	{
		this.firstname.sendKeys(fn);
	}
	public void enterLN(String ln)
	{
		this.lastname.sendKeys(ln);
	}
	public void enterCompnay(String co)
	{
		this.company.sendKeys(co);
	}
	public void enterAddress1(String add1)
	{
		this.address1.sendKeys(add1);
	}
	public void enterAddress2(String add2)
	{
		this.address2.sendKeys(add2);
	}
	public void selectCountry(String c)
	{
		Select testcountry= new Select(country);
		testcountry.selectByVisibleText(c);
		
	}
	public void enterState(String st)
	{
		this.state.sendKeys(st);
	}
	public void entercity(String city)
	{
		this.city.sendKeys(city);
	}
	public void enterZip(String zip)
	{
		this.zipcode.sendKeys(zip);
	}
	public void enterMob(String mob)
	{
		this.mobile_number.sendKeys(mob);
	}
	public void clickCreateAccount()
	{
		createaccount.click();
	}
	public void switchTab() 
	{  /*
		System.out.println("Retrying...\n");
		System.out.println("Switching tabs");
		Object[] initialHandle = driver.getWindowHandles().toArray();
		driver.switchTo().window((String) initialHandle[0]);
		*/
		driver.switchTo().alert().dismiss(); 
	}
}
