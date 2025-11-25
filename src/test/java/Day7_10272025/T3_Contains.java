package Day7_10272025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
 // contains in Xpath is used to locate elements with partial attribute values

public class T3_Contains {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.bing.com");
        //wait for 2 seconds to normalize the automation speed
        Thread.sleep(3000);

        //using contains, click on the copilot link
        driver.findElements(By.xpath("//*[contains(@class,'scope')]")).get(2).click();

    }
}//end of class
