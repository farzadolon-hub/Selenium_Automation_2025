package Day7_10272025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//WebElement

public class T1_Webelement_Mlcalc {
    public static void main(String[] args) throws InterruptedException {
        //setup chromoptions to maximized and incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");
        WebDriver driver = new ChromeDriver(options);

        //navigate to mlcalc homepage
        driver.navigate().to("https://www.mlcalc.com");
        //wait for 2 seconds to normalize the automation speed
        Thread.sleep(3000);

        //clear and then enter a new Purchase price
        WebElement pPrice = driver.findElement(By.xpath("//*[@id='ma']"));
        //clear the existing price
        pPrice.clear();
        //enter a new price
        pPrice.sendKeys("400000");
    }//end of main
}//end of class
