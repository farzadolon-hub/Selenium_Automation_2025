package Day9_11132025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class T1_Select_Statement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator
        driver.get("https://www.mortgagecalculator.org");
        Thread.sleep(2500);

        //select december from the start month dropdown
        WebElement strtMonth = driver.findElement(By.xpath("//*[contains(@name,'start_month')]"));

        Select dropdown = new Select(strtMonth);
        //select by visible text
        //dropdown.selectByVisibleText("Dec");
        //select by value
        dropdown.selectByValue("12");
        //select by index
        //dropdown.selectByIndex(11);
        Thread.sleep(2000);
        driver.quit();
    }
}
