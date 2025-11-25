package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class ActionItem3 {
    public static void main(String[] args) throws InterruptedException {
        //creating doctors Arraylist
        ArrayList <String> doctors = new ArrayList<>();
        doctors.add("Pediatrician");
        doctors.add("Cardiologist");
        doctors.add("Dermatologist");
        //initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //add maximized argument to ChromeOptions
        options.addArguments("start-maximized");
        //add headless argument to ChromeOptions
        //options.addArguments("headless");
        //initialize the webdriver
        WebDriver driver = new ChromeDriver(options);
        //intiialize for loop
        for (int i = 0; i < doctors.size(); i++) {
            //navigate to WebMD home page
            driver.navigate().to("https://www.webmd.com");
            driver.manage().window().maximize();
            //capture the tittle of the page
            String actualTittle = driver.getTitle();
            //verify the actual tittle matches the expected WebMD tittle
            if (actualTittle.equals ("WebMD - Better information. Better health.")){
                System.out.println("Tittle matches as expected");

            } else {
                System.out.println("Tittle doesn't match. Actual tittle is : " + actualTittle);
            }
            Thread.sleep(3000);
            //click on find a doctor link
            driver.findElement(By.xpath("//*[text()='Find a Doctor']")).click();//wait for 2 seconds
            Thread.sleep(1000);
            //click on find provider by speciality
            driver.findElements(By.xpath("//*[text()='Find Providers by Specialty']")).get(0).click();
            Thread.sleep(1000);
            //click on view all
            driver.findElements(By.xpath("//*[text()=' View All ']")).get(0).click();
            //wait for 2 seconds
            Thread.sleep(2000);
            //enter a specialist on the search field from doctors arraylist
            driver.findElement(By.xpath("//*[@id='searchkeywords_desktop']")).sendKeys(doctors.get(i));
            Thread.sleep(1000);
            //submit on the search button
            driver.findElement(By.xpath("//*[text()='Search']")).submit();
            //wait for 5 seconds
            Thread.sleep(5000);
            //capture and print the search result only index number
            String results = driver.findElement(By.xpath("//*[@class='count-txt']")).getText();
            String[] arrayResults = results.split(" ");
            System.out.println("My search number for " + doctors.get(i) + " is " + arrayResults[0]);
        }//end of for loop
        //quit the driver
       //driver.quit();


    }//end of main
}//end of class
