package Day6_10212025;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_GetTittle {
    public static void main(String[] args) {
        //initialize the webdriver
        WebDriver driver = new ChromeDriver();
        //navigate to google home page
        driver.navigate().to("https://www.google.com");
        //maximize the browser
        driver.manage().window().maximize();
        //capture the tittle of the page
        String actualTittle = driver.getTitle();
        //System.out.println("Actual Tittle: " + actualTittle);
        //verify the actual tittle matches the expected Google tittle
        if (actualTittle.equals("Google")) {
            System.out.println("Tittle matches as expected");
        } else {
            System.out.println("Tittle doesn't match. Actual tittle is : " + actualTittle);
        }
    }//end of main
}//end of class
