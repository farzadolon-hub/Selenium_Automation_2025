package Day6_10212025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T4_FindElements {
    public static void main(String[] args) throws InterruptedException {
        //ChromOptions is a command in selenium that utilizes some preconditions for your chrome browser

        //initialize ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add incognito argument to ChromeOptions
        options.addArguments("incognito");
        //add maximized argument to ChromeOptions
        //options.addArguments("start-maximized");
        //add headless argument to ChromeOptions
        //options.addArguments("headless");

        //define the webdriver with chrome options
        WebDriver driver = new ChromeDriver(options);
        //navigate to bing home page
        System.out.println("Navigating to UHC home page");
        driver.navigate().to("https://www.uhc.com");

        Thread.sleep(1000);

        //click on shop insurance link
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();
        //click on health insurance plans link
        //Thread.sleep(3000);
        driver.findElements(By.xpath("//*[text()='Health insurance plans']")).get(2).click();


        //add driver.quit to terminate your session instantly
        // driver.quit();;
    }
}