package advance;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest {

	ExtentReports report;
	@BeforeSuite
	public void configBS() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		//add evironment info & create test
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-11");
		report.setSystemInfo("BROWSER", "Chrome-1100");
		
	}
	
	@AfterSuite
	public void configAS() {
		report.flush();	
	}
	
	@Test
	public void createContactTest() {
		
		WebDriver driver = new EdgeDriver();
		driver.get("http://49.249.28.218:8888/index.php?action=index&module=Home");
		
		TakesScreenshot ss = (TakesScreenshot)driver;
		//extent report supports BASE64
		String filepath = ss.getScreenshotAs(OutputType.BASE64);
		
		//spark report config
	 ExtentTest test = report.createTest("createContactTest");
		
		test.log(Status.INFO,"Login to app");
		test.log(Status.INFO,"Navigate to app");
		test.log(Status.INFO,"Create contact");
		if ("HDFCc".equals("HDFC")) {
			test.log(Status.PASS, "contact is created");
		} else {
			test.addScreenCaptureFromBase64String(filepath, "ErrorFile");
		}
		test.log(Status.INFO,"Logout");
	}
}
