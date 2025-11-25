package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Static_Methods_Logger {




    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            status.log(LogStatus.PASS,"Successfully sent keys on element " + elementName);
        } catch ( Exception e) {
            System.out.println("Unable to click on element: " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to send keys on element " + elementName + " " + e);
        }

    }//end of click method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
            status.log(LogStatus.PASS,"Successfully sent keys on element " + elementName);
        } catch ( Exception e) {
            System.out.println("Unable to click on element: " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to send keys on element " + elementName + " " + e);
        }
    }//end of click method by index
    //method to submit on any element
    public static void submitMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).submit();
            status.log(LogStatus.PASS,"Succesfully submit on " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to click on element " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to submit on element " + elementName + " " + e);
        }
    }//end of submit method

    //method to sendkeys on any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);

            status.log(LogStatus.PASS,"Successfully sent keys on element " + elementName);
        } catch ( Exception e) {
            System.out.println("Unable to send keys on element: " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to send keys on element " + elementName + " " + e);
        }
    }//end of sendkeys method

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            status.log(LogStatus.PASS,"Successfully sent keys on element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            status.log(LogStatus.FAIL,"Unable to send keys on element " + elementName + " " + e);
        }//end of try catch
        return returnValue;
    }//end of get text method

    //method for chromeoptions with webdriver
    public static WebDriver createChromeDriver(boolean headless, boolean incognito, boolean startMaximized, String... extraArgs) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            // use the newer headless mode flag if supported
            options.addArguments("--headless=new");
        }
        if (incognito) {
            options.addArguments("--incognito");
        }
        if (startMaximized) {
            options.addArguments("--start-maximized");
        }
        if (extraArgs != null) {
            for (String arg : extraArgs) {
                if (arg != null && !arg.trim().isEmpty()) {
                    options.addArguments(arg.trim());
                }
            }
        }

        WebDriver driver = new ChromeDriver(options);
        if (startMaximized) {
            try {
                driver.manage().window().maximize();
            } catch (Exception ignored) { }
        }
        return driver;
    }

    //method for select by visible text
    public static void selectByVisibleTextMethod(WebDriver driver, String xpath1, String xpath2, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath1))).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath2))).click();
            //Select dropdown = new Select(driver.findElement(By.xpath(xpath)));
            //dropdown.selectByVisibleText(visibleText);
        } catch ( Exception e) {
            System.out.println("Unable to select by visible text on element: " + elementName + " " + e);
        }
    }//end of select by visible text method

    //method for switching tabs
    public static void switchToTab(WebDriver driver, int index, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(index));

        } catch ( Exception e) {
            System.out.println("Unable to switch to tab on element: " + elementName + " " + e);
        }
    }//end of switch to tab method

    public static String captureTitle(WebDriver driver, String elementName, ExtentTest status) {
        String title = "";
        try {
            title = driver.getTitle();
            System.out.println("Successfully captured title: " + title);
            status.log(LogStatus.PASS, "Successfully captured title: " + title);
        } catch (Exception e) {
            System.out.println("Unable to capture title for element: " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to capture title for element: " + elementName + " | Exception: " + e);
        }
        return title;
    }//end of captureTitle


}//end of class

