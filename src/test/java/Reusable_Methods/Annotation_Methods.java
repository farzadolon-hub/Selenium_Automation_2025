package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class Annotation_Methods {

   public static WebDriver driver;
   public static ExtentReports reports; //this will create the report file
   public static ExtentTest logger; //this will define a test step and generate the logs under the test step

    @BeforeSuite
    public void setUpSuite(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //define the report path here
        reports = new ExtentReports("src/html_report/automation_Report.html",true);
    }//end of setUpSuite
    @AfterSuite
    public void postActions(){
        driver.quit();
        //we need to end the logger/status for all tests within a test class
        reports.endTest(logger);
        //write everything to the report
        reports.flush();
    }//end of quitSuite

    @BeforeMethod
    public void captureTestName(Method methodName){
        //this method will capture the test name before every @ test annotation method
        logger = reports.startTest(methodName.getName());

    }

}//end of class
