package Day3_10132025;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URL;

public class T3_WebDriver {
    public static void main(String[] args) throws InterruptedException {

        //set up your wed driver to use a specific browser you want
        WebDriver driver = new ChromeDriver();

        //step 2: navigate to an url to open your browser
        driver.navigate().to( "http://www.google.com");

        //step 3 : maximize the browser/driver
        driver.manage().window().maximize();
        Thread.sleep(2000);

        //step 4 : close the browser
        driver.close();
    }//end of main
}//end of class
