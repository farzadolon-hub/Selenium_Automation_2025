package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionItem_2 {
    public static void main(String[] args) throws InterruptedException {

        //initialize and define the web Driver
        WebDriver driver = new ChromeDriver();
        //navigate to the url
        driver.navigate().to("https://search.brave.com ");
        driver.manage().window().maximize(); //optional
        Thread.sleep(3000);
        //enter the keyword "soccer" on the search field
        driver.findElement(By.xpath("//*[@id='searchbox']")).sendKeys("Soccer");
        Thread.sleep(2000);
        //click on the search bar
        driver.findElement(By.xpath("//*[@id='submit-button']")).submit();
        Thread.sleep(2000);
        //capture the search result and print it
        String result = driver.findElement(By.xpath("//*[@id='info-banners']")).getText();
       System.out.println("Result is " + result);
       //quit the session
       // driver.quit();
    }//end of main
}//end of class
