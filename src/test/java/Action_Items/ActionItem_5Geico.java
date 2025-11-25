package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class ActionItem_5Geico {
    public static void main(String[] args) throws InterruptedException {

        //intialize the Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        //define the WebDriver with Chrome driver and pass the options
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        //Create array list for zip codes, first names, last names, DOBs, and addresses
        ArrayList<String> zipCodes = new ArrayList<>();
        zipCodes.add("11218");
        zipCodes.add("11230");

        ArrayList<String> firstNames = new ArrayList<>();
        firstNames.add("John");
        firstNames.add("Jane");

        ArrayList<String> lastNames = new ArrayList<>();
        lastNames.add("Doe");
        lastNames.add("Smith");

        ArrayList<String> dobs = new ArrayList<>();
        dobs.add("01/01/1990");
        dobs.add("02/02/1985");

        ArrayList<String> addresses = new ArrayList<>();
        addresses.add("123 Test St, Brooklyn, NY");
        addresses.add("456 Sample Ave, Queens, NY");

        for (int i = 0; i < zipCodes.size(); i++) {
            //Navigate to geico.com
            driver.get("https://www.geico.com");
            //wait for page to load
            Thread.sleep(2000);
            //Enter zip code
            try {
                WebElement sendZipCode = driver.findElement(By.xpath("//*[@id='ssp-service-zip']"));
                sendZipCode.clear();
                sendZipCode.sendKeys(zipCodes.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter zip code: " + e);
            }
            //Select homeowners
            try {
                driver.findElements(By.xpath("//*[text()='Homeowners']")).get(3).click();
            } catch (Exception e) {
                System.out.println("Unable to select homeowners: " + e);
            }
            //Scroll down(webpage is scrolling down automatically when element is clicked)
            //Click on start my quote
            Thread.sleep(2000);
            try {
                driver.findElements(By.xpath("//*[text()='Start My Quote']")).get(0).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Start My Quote: " + e);
            }
            Thread.sleep(3000);
            //Enter first name
            try {

                WebElement firstNameField = driver.findElement(By.xpath("//*[@aria-label='First Name']"));
                firstNameField.click();
                Thread.sleep(2000);
                firstNameField.sendKeys(firstNames.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter first name with primary locator: " + e);

            }
            //Enter last name
            try {
                WebElement lastNameField = driver.findElements(By.xpath("//*[contains(@id,'Id_GiveLastName')]")).get(1);
                lastNameField.clear();
                lastNameField.sendKeys(lastNames.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter last name: " + e);
            }
            //Enter date of birth
            try {
                WebElement dobField = driver.findElements(By.xpath("//*[contains(@id,'Id_GiveDateOfBirth')]")).get(1);
                dobField.clear();
                dobField.sendKeys(dobs.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter date of birth: " + e);
            }
            Thread.sleep(3000);
            //Scroll down by pixel until we see the next button and click on it
            try {
                WebElement nextButton = driver.findElement(By.xpath("//*[text()='Next']"));
                JavascriptExecutor jse = (JavascriptExecutor) driver;
                jse.executeScript("scroll(0,400);");
                Thread.sleep(1000);
                nextButton.click();
            } catch (Exception e) {
                System.out.println("Unable to click on Next button: " + e);
            }
            Thread.sleep(2000);
            //Enter address
            try {
                WebElement addressField = driver.findElement(By.xpath("//*[@placeholder='Enter a location']"));
                addressField.clear();
                addressField.sendKeys(addresses.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter address: " + e);
            }
            Thread.sleep(2000);
            //Click next
            try {
                driver.findElement(By.xpath("//*[text()='Next']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Next button after entering address: " + e);
            }
            Thread.sleep(2000);
            //To begin a new quote checked yes button
            try {
                driver.findElement(By.xpath("//*[@value='Yes']")).click();
            } catch (Exception e) {
                System.out.println("Unable to select Yes button: " + e);
            }
            Thread.sleep(4000);
            //Click next
            try {
                driver.findElement(By.xpath("//*[text()='Next']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Next button after Yes selection: " + e);
            }
            Thread.sleep(4000);
            //capture and print the message
            try {
                WebElement message = driver.findElement(By.xpath("//*[@id='salesForm']"));
                System.out.println("The message is: " + message.getText());
            } catch (Exception e) {
                System.out.println("Unable to capture the message: " + e);
            }
        }//end of for loop
        //quit the driver
        //driver.quit();
    }//end of main
}//end of class

/*
1.Navigate to geico.com
2. enter zip code  //*[@id='ssp-service-zip']
3. select homeowners //*[text()='Homeowners'].get(3)
4. Scroll down
5. click on start my quote //*[text()='Start My Quote'].get(0)
6. enter first name,//*[contains(@id,'Id_GiveFirstName')].get(1) //*[aria-label='First Name']
7.last name //*[contains(@id,'Id_GiveLastName')].get(1)
8.date of birth //*[contains(@id,'Id_GiveDateOfBirth')].get(1)
9. scroll down into view until we see the next button //*[text()='Next']
10. click next //*[text()='Next']
11. enter address //*[@placeholder='Enter a location']
12. click next //*[text()='Next']
13.to begin a new quote checked yes button //*[@value='Yes'] as I entered the address manually
14. click next //*[text()='Next']
15. capture and print the message. //*[@id='salesForm']*/
