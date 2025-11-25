package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;

public class ActionItem_5 {
    public static void main(String[] args) throws InterruptedException {

        //intialize the Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        //define the WebDriver with Chrome driver and pass the options
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        //create an ArrayList with 2 values for zipCode, policyStart, firstName, lastName, streetAdd, dob, coFirstName and coLastName
        ArrayList<String> zipCode = new ArrayList<>();
        zipCode.add("11218");
        zipCode.add("11230");

        ArrayList <String> policyStart = new ArrayList<>();
        policyStart.add("12/15/2024");
        policyStart.add("01/01/2025");

        ArrayList <String> firstName = new ArrayList<>();
        firstName.add("John");
        firstName.add("Jane");

        ArrayList <String> lastName = new ArrayList<>();
        lastName.add("Doe");
        lastName.add("Smith");

        ArrayList <String> streetAdd = new ArrayList<>();
        streetAdd.add("123 Test St");
        streetAdd.add("456 Sample Ave");

        ArrayList <String> dob = new ArrayList<>();
        dob.add("01/01/1990");
        dob.add("02/02/1985");

        ArrayList <String> coFirstName = new ArrayList<>();
        coFirstName.add("Alice");
        coFirstName.add("Bob");

        ArrayList <String> coLastName = new ArrayList<>();
        coLastName.add("Johnson");
        coLastName.add("Williams");


        //streetAdd.add("123 Test St");
        //streetAdd.add("456 Sample Ave");




        //initialize the for loop
        for (int i = 0; i < 3; i++) {
            //navigate to Statefarm website
            driver.navigate().to("https://www.statefarm.com");

            Thread.sleep(2000);

            //click on Get a Quote link
            try {
                driver.findElement(By.xpath("//span[text()='Get a Quote']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Get a Quote link " + e);
            }
            Thread.sleep(2000);
            //select dropdown as homeowners
            try {
                WebElement proHomeowner = driver.findElement(By.xpath("//*[@name='productName']"));
                Select dropdown = new Select(proHomeowner);//create select command
                dropdown.selectByVisibleText("Homeowners");
            } catch (Exception e) {
                System.out.println("Unable to select homeowners from dropdown " + e);
            }
            //enter a real zip code
            try {
                WebElement zipCodeField = driver.findElement(By.xpath("//*[@name='zipCode']"));
                zipCodeField.clear();
                zipCodeField.sendKeys(zipCode.get(i));
            } catch (Exception e) {
                System.out.println("Unable to enter zip code " + e);

            }
            Thread.sleep(2000);
            //click on Start a Quote link
            try {
                driver.findElement(By.xpath("//*[text()='Start a quote']")).click();
            } catch (Exception e) {
                System.out.println("Unable to click on Start a Quote link " + e);
            }
            Thread.sleep(2000);



        }//end of for loop

       //quit the driver
        //driver.quit();

    }//end of main method
}//end of java class

/*click on Get a Quote link //*[text()='Get a Quote']
select dropdown as homeowners //*[@name='productName']
enter a real zip code //*[@name='zipCode']
 */
//Click on start a Quote link //*[text()='Start a quote']
//Enter your policy start date //*[contains(@id,'policyStartDate')]



