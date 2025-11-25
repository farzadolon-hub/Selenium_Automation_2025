package Day4_10142025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T2_get_result {
    public static void main(String[] args) throws InterruptedException {

        //intialize and define the webdriver
        WebDriver driver = new ChromeDriver();

        //navigate to google website
        driver.navigate().to("https://www.bing.com");

        driver.manage().window().maximize(); //optional
        Thread.sleep(2000);
        //enter a keyword sports on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("cricket");
        Thread.sleep(2000);
        //click on search icon
        driver.findElement(By.xpath("//*[@id='search_icon']")).click();

        //capture the search results and print it
        String results = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
        System.out.println("Result is: " + results);

        //quit the session
        driver.quit();

    }
}
