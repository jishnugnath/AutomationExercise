package testCases;

import static org.testng.Assert.fail;

import org.openqa.selenium.Alert;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Utilities.LoginReportLibrary;
import pageObjects.AccountCreatedSuccessPage;
import pageObjects.AccountDeletePage;
import pageObjects.AccountInfoReg;
import pageObjects.HomePage;
import pageObjects.LoggedInHomePage;
import pageObjects.RegisterLogin;
import testBase.baseClass;

public class TC001_Login extends baseClass {
	HomePage hp;
	LoginReportLibrary lb= new LoginReportLibrary();

	@Test
	public void LoginTest() throws InterruptedException {		
		hp = new HomePage(driver);
		lb.testCreate("Test Case - 001");
		logger.info("Validating Sign Up button");
		lb.logCreate(true, "Homepage of the Site", true);
		hp.clickSignUpLogin();
		logger.info("SignUp/Login Page launched");
		lb.logCreate(true, "SignUp/Login Page", true);
		RegisterLogin rl = new RegisterLogin(driver);
		logger.info("Entering Name");
		rl.typeName(p.getProperty("username"));
		logger.info("Entering Email");
		rl.typeEmail(p.getProperty("email"));
		Thread.sleep(5000);
		lb.logCreate(true, "Entered Username and email", true);
		rl.clickSignUp();
		boolean b = rl.mailExists();
		if (b) {
			logger.error("Mail already exist");
			lb.logCreate(false, "Mail already exist", true);
			fail();
			
		}
		logger.info("Launching additional details page");
		AccountInfoReg air = new AccountInfoReg(driver);
		if (air.verifypage() == false) {
			fail();
			logger.info("Additional Details page is not launched");
		}
		logger.info("Entering additional details");
		Thread.sleep(8000);
		logger.info("Selecting Title");
		air.Selecttitle("Mr");
		String pw = p.getProperty("password");
		logger.info("Entering Password: " + pw);
		air.enterPassword(pw);
		logger.info("Entering Date of Birth");
		air.selectDOB("6", "November", "1996");
		logger.info("Checking the box for News Letter");
		lb.logCreate(true, "Details",true);
		air.scrolltoCheck();
		air.selectcheckBox1();
		logger.info("Checking the box for Special Offers");
		air.selectcheckBox2();
		Thread.sleep(8000);
		logger.info("Entering Firstname");
		air.enterFN("Navas");
		logger.info("Entering Lastname");
		air.enterLN("Kyler");
		logger.info("Entering Company Name");
		air.enterCompnay("RoxCorp");
		logger.info("Entering Address Line 1");
		air.enterAddress1("01 Mumbai");
		Thread.sleep(8000);
		air.scrolltoPW();
		lb.logCreate(true, "Details",true);
		logger.info("Entering Address Line 2");
		air.enterAddress2("Maharashta, India");
		logger.info("Selecting Country");
		air.selectCountry("India");
		logger.info("Entering City");
		air.entercity("Mumbai");
		logger.info("Entering State");
		air.enterState("Maharashta");
		logger.info("Entering Zip Code");
		air.enterZip("600123");
		logger.info("Entering Mobile Number");
		air.enterMob("9012345678");
		Thread.sleep(6000);
		air.scrolltoAddress1();
		lb.logCreate(true, "Details",true);
		logger.info("Clicking on create account");
		air.clickCreateAccount();
		Thread.sleep(5000);
		logger.info("Validating Account Creation is success");
		AccountCreatedSuccessPage csp = new AccountCreatedSuccessPage(driver);
		if (csp.verifyPage() == false) {
			logger.info("Account Creation is Failed");
			lb.logCreate(false,"Account Creation failed",true);
			fail();
		}
		logger.info("Account Creation is Success");
		lb.logCreate(true, "Account Creation is Success",true);
		csp.clickContinue();
		LoggedInHomePage Lih = new LoggedInHomePage(driver);
		if (Lih.verifyPage() == false) {
			logger.info("Error - Couldn't load home Page");
			lb.logCreate(false, "Home Page is not loaded",true);
			fail();
		}
		logger.info("Homepage Loaded");
		String user = Lih.getUsername();
		logger.info("Logged in as : " + user);
		logger.info("Deleting the account for : " + user);
		lb.logCreate(true, "Home Page after Login",true);
		Lih.deleteAccount();
		AccountDeletePage adp= new AccountDeletePage(driver);
		if (adp.verifyPage() == false) {
			logger.info("Account Deletion is Failed");
			lb.logCreate(false,"Account Delete faced an error",true);
			fail();
		}
		logger.info("Account Deletion is Success");
		lb.logCreate(true,"Account Deletion is success",true);
		adp.clickContinue();


	}
	@AfterClass
	public void ReportEnd()
	{
		lb.onCustomFinish();
	}
}
