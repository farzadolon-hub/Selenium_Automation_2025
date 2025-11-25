package Day8_10282025;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollByPixels {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing homepage
        driver.navigate().to("https://www.mortgagecalculator.org");

        Thread.sleep(2500);

        //call the scroll by pixels method
        JavascriptExecutor jse = (JavascriptExecutor)driver;
        //scroll towards the bottom of the page with 400 pixels
        jse.executeScript("scroll(0,400)");

        Thread.sleep(2500);//this is to pause for view ans we will scroll back up 400 pixels
        jse.executeScript("scroll(0,-400)");


    }//end of main
}//end of class
