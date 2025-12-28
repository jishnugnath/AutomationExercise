package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
	public HomePage(WebDriver driver) {
		super(driver);
	}
//Locators
	WebElement Home = driver.findElement(By.xpath("//i[@class='fa fa-home']"));
	WebElement Products = driver.findElement(By.xpath("//i[@class='material-icons card_travel']"));
	WebElement Cart = driver.findElement(By.xpath("//li//i[@class='fa fa-shopping-cart']"));
	WebElement SignUpLogin = driver.findElement(By.xpath("//li//i[@class='fa fa-lock']"));
	WebElement TestCases = driver.findElement(By.xpath("//a[text()=' Test Cases']"));
	WebElement APITesting = driver.findElement(By.xpath("//a[text()=' API Testing']"));
	WebElement VideoTut = driver.findElement(By.xpath("//a[text()=' Video Tutorials']"));
	WebElement ContactUs = driver.findElement(By.xpath("//a[text()=' Contact us']"));
//Methods
	public void clickHome() {
	Home.click();
	}
	public void clickProducts() {
	Products.click();
	}
	public void clickCart() {
	Cart.click();
	}
	public void clickSignUpLogin() {
	SignUpLogin.click();
	}
	public void clickTestCases() {
	TestCases.click();
	}
	public void clickAPITesting() {
	APITesting.click();
	}
	public void clickVideoTut() {
	VideoTut.click();
	}
	public void clickContactUs() {
	ContactUs.click();
	}
}

