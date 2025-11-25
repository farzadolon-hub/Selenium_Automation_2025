package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Static_Methods {




    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
        } catch ( Exception e) {
            System.out.println("Unable to click on element: " + elementName + " " + e);
        }

    }//end of click method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        } catch ( Exception e) {
            System.out.println("Unable to click on element: " + elementName + " " + e);
        }
    }//end of click method by index

    //method to sendkeys on any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementName){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        } catch ( Exception e) {
            System.out.println("Unable to send keys on element: " + elementName + " " + e);
        }
    }//end of sendkeys method

    // method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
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
}//end of class
