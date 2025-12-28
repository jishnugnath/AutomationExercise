package testCases;

import static org.testng.Assert.fail;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Utilities.ExcelUtility;
import Utilities.LoginReportLibrary;
import Utilities.RegisterDataProvider;
import pageObjects.AccountCreatedSuccessPage;
import pageObjects.AccountInfoReg;
import pageObjects.HomePage;
import pageObjects.LoggedInHomePage;
import pageObjects.RegisterLogin;
import testBase.baseClass;

public class RegressionLoginTest extends baseClass{
	ExcelUtility ut;
	HomePage hp;
	LoginReportLibrary lb= new LoginReportLibrary();
	int j=1;
	@Test(dataProvider="RegisterData",dataProviderClass=RegisterDataProvider.class)
	void verify_Registration(String title,String name,String email,String password,String dob,String newsletter, String	offers,String fn,String ln,String company,String add1,String add2,String cont,String state, String city, String zip,String mobile) throws IOException, InterruptedException
	//String exp,String act,String Status
	{
		FileReader file= new FileReader(".//src/test/resources/config.properties");
		p=new Properties();
		p.load(file);
		String path=p.getProperty("path");
		ut=new ExcelUtility(path);
		hp = new HomePage(driver);
		lb.testCreate("Test Case : "+j);
		hp.clickSignUpLogin();
		RegisterLogin rl = new RegisterLogin(driver);
		logger.info("Entering Name");
		rl.typeName(name);
		logger.info("Entering Email");
		rl.typeEmail(email);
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
		air.Selecttitle(title);
		String pw = p.getProperty("password");
		logger.info("Entering Password: " + pw);
		air.enterPassword(password);
		logger.info("Entering Date of Birth");
		String[] dobarray= getDateParts(dob);
		air.selectDOB(dobarray[0],dobarray[1], dobarray[2]);
		logger.info("Checking the box for News Letter");
		lb.logCreate(true, "Details",true);
		air.scrolltoCheck();
		if(newsletter=="TRUE" || newsletter=="True")
		air.selectcheckBox1();
		logger.info("Checking the box for Special Offers");
		if(offers=="TRUE" || offers=="True")
		air.selectcheckBox2();
		Thread.sleep(8000);
		logger.info("Entering Firstname");
		air.enterFN(fn);
		logger.info("Entering Lastname");
		air.enterLN(ln);
		logger.info("Entering Company Name");
		air.enterCompnay(company);
		logger.info("Entering Address Line 1");
		air.enterAddress1(add1);
		Thread.sleep(8000);
		air.scrolltoPW();
		lb.logCreate(true, "Details",true);
		logger.info("Entering Address Line 2");
		air.enterAddress2(add2);
		logger.info("Selecting Country");
		air.selectCountry(cont);
		logger.info("Entering City");
		air.entercity(city);
		logger.info("Entering State");
		air.enterState(state);
		logger.info("Entering Zip Code");
		air.enterZip(zip);
		logger.info("Entering Mobile Number");
		air.enterMob(mobile);
		Thread.sleep(6000);
		air.scrolltoAddress1();
		lb.logCreate(true, "Details",true);
		logger.info("Clicking on create account");
		air.scrolltoCreateAccount();
		air.clickCreateAccount();
		Thread.sleep(5000);
		logger.info("Validating Account Creation is success");
		AccountCreatedSuccessPage csp = new AccountCreatedSuccessPage(driver);
		if (csp.verifyPage() == false) {
			logger.info("Account Creation is Failed");
			lb.logCreate(false,"Account Creation failed",true);
			ut.setCellData(p.getProperty("sheet"), j,18,"Failed");
			fail();
			j++;
		}
		logger.info("Account Creation is Success");
		lb.logCreate(true, "Account Creation is Success",true);
		csp.clickContinue();
		LoggedInHomePage Lih = new LoggedInHomePage(driver);
		if (Lih.verifyPage() == false) {
			logger.info("Error - Couldn't load home Page");
			lb.logCreate(false, "Home Page is not loaded",true);
			ut.setCellData(p.getProperty("sheet"), j,18,"Failed");
			fail();
			j++;
		}
		logger.info("Homepage Loaded");
		ut.setCellData(p.getProperty("sheet"), j,17,"Success");
		logger.info("Loggong out from : "+ name);
		Lih.clicklogOut();
		j++;	
	}
	@AfterClass
	public void ReportEnd()
	{
		lb.onCustomFinish();
	}

}
