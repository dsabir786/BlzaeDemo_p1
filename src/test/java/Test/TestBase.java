package Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class TestBase {

	WebDriver driver;
	
	Logger logger  = LogManager.getLogger(this.getClass());
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeSuite
	void Report() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/extentreport.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
	}
	
	@BeforeMethod
	void Setup() {
		test =extent.createTest("test45");
		driver = new ChromeDriver();
		logger.info("open th browser");
		test.info("open the browser");
		driver.manage().window().maximize();
		logger.info("max the browser");
		test.info("max the browser");
		driver.get("https://blazedemo.com/");
		logger.info("navigate to url"+driver.getCurrentUrl());
		test.info("navigate to url"+driver.getCurrentUrl());		
	}
	@AfterMethod
	void Close() {
		//driver.quit();
	}
	@AfterSuite
	void Compl_report() {
		extent.flush();
	}
}
