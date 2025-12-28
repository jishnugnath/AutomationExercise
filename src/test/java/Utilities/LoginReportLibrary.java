package Utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.baseClass;

public class LoginReportLibrary {
	String repname;
	public ExtentSparkReporter reporter;
	public ExtentReports report;
	public ExtentTest test;
	public LoginReportLibrary() {
	//Generate timestamp
	SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
	Date dt=new Date();
	String currenttimestamp=df.format(dt);
	repname= "Test-LoginReport-"+currenttimestamp+".html";
	reporter = new ExtentSparkReporter(".\\reports\\" + repname);
	reporter.config().setTheme(Theme.DARK);
	 //Configuration set
	 report=new ExtentReports();
	 report.attachReporter(reporter);
	 //Report set
	
	}
	
	  public void onCustomFinish() {
	  report.flush();
	 
	  }
	  public void testCreate(String s)
	  {
		  test=report.createTest(s);
	  }
		public void logCreate(boolean status, String s, boolean ss) {
			if (status) {
				if (ss) {
					//if status is true and screenshot is true
					try {
						String imgpath = new baseClass().captureScreen("LoginSS_Success");
						test.log(Status.PASS, s, MediaEntityBuilder.createScreenCaptureFromPath(imgpath).build());
					} catch (IOException e) {
						e.printStackTrace();
						test.log(Status.PASS, s + "Screen Capture Failed");
					}
				} else { //if status is true and screenshot is false
					test.log(Status.PASS, s);
				}
			} else {
				if (ss) {
					//if status is false and screenshot is true
					try {
						String imgpath = new baseClass().captureScreen("LoginSS_Fail");
						test.log(Status.FAIL, s, MediaEntityBuilder.createScreenCaptureFromPath(imgpath).build());
					} catch (IOException e) {
						e.printStackTrace();
						test.log(Status.FAIL, s + "Screen Capture Failed");
					}
				} else {//if status is false and screenshot is false
					test.log(Status.FAIL, s);
				}
			}
		}
}
