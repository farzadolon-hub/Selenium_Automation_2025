package Day7_10272025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T2_Arraylist_WebElements {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.bing.com");
        //wait for 2 seconds to normalize the automation speed
        Thread.sleep(3000);

        //Store all the links from the top into an array list web elements so we can click on the 4th link by index
        ArrayList<WebElement> Links = new ArrayList<>(driver.findElements(By.xpath("//*[@role='menuitem']")));
        //click on the 4th link by index
        Links.get(3).click();
    }//end of main
}//end of class
