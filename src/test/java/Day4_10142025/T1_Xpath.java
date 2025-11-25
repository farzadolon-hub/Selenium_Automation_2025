package Day4_10142025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_Xpath {
    public static void main(String[] args) throws InterruptedException {

        //intialize and define the webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to google website
        driver.navigate().to("https://www.bing.com");

        driver.manage().window().maximize(); //optional
        Thread.sleep(2000);
        //enter a keyword sports on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("sports");
        Thread.sleep(2000);
        //click on search icon
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

    }
}
