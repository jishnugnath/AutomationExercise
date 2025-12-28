package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class baseClass {
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	@BeforeClass()
	public void startDriver() throws IOException
	{
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.default_content_setting_values.notifications", 2);
		prefs.put("autofill.profile_enabled", false);
		options.setExperimentalOption("prefs", prefs);
		driver= new ChromeDriver(options);
		logger= LogManager.getLogger(this.getClass());
		FileReader file= new FileReader(".//src/test/resources/config.properties");
		p=new Properties();
		p.load(file);
		driver.get(p.getProperty("appurl"));
		driver.manage().window().maximize();
		

		}
	@AfterClass
	public void endDriver()
	{
		driver.quit();
		}
	//Take Screenshot
	public String captureScreen(String name) throws IOException{
		SimpleDateFormat df=new SimpleDateFormat("yyyyMMddhhmmss");
		Date dt=new Date();
		String currenttimesstamp=df.format(dt);
		TakesScreenshot ss=(TakesScreenshot) driver;
		File sourcefile=ss.getScreenshotAs(OutputType.FILE);
		String target=System.getProperty("user.dir")+"\\screenshots\\"+name+"_"+currenttimesstamp+".png";
		File targetfile=new File(target);
		sourcefile.renameTo(targetfile);
		//FileUtils.copyFile(sourcefile, new File(target));
		return target;
	}
	//Split d-m-yyyy to 
    /* public String[] getDateParts(String dateStr) {
        // Define input format (d/M/yyyy handles 1 or 2 digits for day/month)
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("d/M/yy");
        
        // Parse the input string
        LocalDate date = LocalDate.parse(dateStr, inputFormatter);

        // Extract components
        String day = String.valueOf(date.getDayOfMonth());
        String month = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        String year = String.valueOf(date.getYear());

        // Return as a String array
        return new String[] { day, month, year };
    } */
    public String[] getDateParts(String dateStr) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("d/M/yy");
        LocalDate date = LocalDate.parse(dateStr, inputFormatter);

        // Adjust pivot: treat years 00–49 as 2000–2049, and 50–99 as 1950–1999
        int year = date.getYear();
        if (year >= 2000 && year <= 2049) {
            // leave as is
        } else if (year >= 2050 && year <= 2099) {
            year -= 100; // shift back to 1900s
            date = date.withYear(year);
        }

        String day = String.valueOf(date.getDayOfMonth());
        String month = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        String yearStr = String.valueOf(date.getYear());

        return new String[] { day, month, yearStr };
    }

    
}



