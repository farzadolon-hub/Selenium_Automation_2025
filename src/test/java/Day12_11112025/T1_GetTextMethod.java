package Day12_11112025;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T1_GetTextMethod {
    public static void main(String[] args) {

        //set up the web driver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");
        WebDriver driver = new ChromeDriver(options);

        //navigate to aol home page
        driver.navigate().to("https://www.aol.com");

        //enter a search keyword on the search field
        Reusable_Methods.Static_Methods.sendKeysMethod(driver,"//*[@name='q']","Cars","Search Field");

        //click on search button
        Reusable_Methods.Static_Methods.clickMethod(driver,"//*[@name='submitIcon']","Search Button");

        //capture and print the search results
        String result = Reusable_Methods.Static_Methods.getTextMethod(driver,"//*[@class='dd fst lst']","Search Results");
        String [] resultArray = result.split(" ");
        System.out.println("Search results are: " + resultArray[1]);

        //quit the driver
        driver.quit();

    }//end of main
}//end class
