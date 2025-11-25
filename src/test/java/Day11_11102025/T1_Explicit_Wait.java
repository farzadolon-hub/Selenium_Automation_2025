package Day11_11102025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class T1_Explicit_Wait {
    public static void main(String[] args) {
        //set up webdriver
        WebDriver driver = new ChromeDriver();
        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");

        //set up your explicit wait here to set your time limit
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));

        //search for a keyword on bing search engine
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='q']"))).sendKeys("Cars");
        //for webelement
        //wait.until(expectedConditions.visibilityofAllElementsLocatedBy(By.xpath(""))).get(0).sendKeys("Cars");
        //click on search icon
        //wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='search_icon']"))).click();
        //capture the search result text
       // String result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='sb_count']"))).getText();
        //print the search result
        //System.out.println("Search result text is: " + result);

    }//end of main
}//end of class
