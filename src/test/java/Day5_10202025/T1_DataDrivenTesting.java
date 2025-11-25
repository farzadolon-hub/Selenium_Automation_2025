package Day5_10202025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T1_DataDrivenTesting {
    public static void main(String[] args) {
        //Intialize ArrayList for sports
        ArrayList<String>sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Tennis");
        sports.add("Cricket");

        //define the webdriver here. Note : Dont put it inside the loop
        WebDriver driver = new ChromeDriver();

        //create a for loop to iterate through the entire sports Arraylist
        for(int i = 0; i < sports.size(); i++) {
            //navigate to google home page
            driver.navigate().to("https://www.bing.com");
            //maximize the driver
            driver.manage().window().maximize();//optional
            //enter a keyword from the sports arraylist on the search field
            driver.findElement(By.xpath("//*[@name='q']")).sendKeys(sports.get(i));
            //submit on the search button
            driver.findElement(By.xpath("//*[@name='q']")).submit();
            //wait for 2 seconds
            //Thread.sleep(2000);
            //capture the search result
            //String result = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
            //print out the result
            // System.out.println("Result for " + sports.get(i) + " is: " + result);
        }
    }
}
