package Action_Items;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class ActionItem_4 {
    public static void main(String[] args) throws InterruptedException {
        ArrayList <Integer> zipCodes = new ArrayList<>();
        zipCodes.add(11218);
        zipCodes.add(11219);
        zipCodes.add(11220);

        //initializing chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");//maximize my Chrome window
        options.addArguments("incognito");//open chrome in incognito mode
        options.addArguments("headless");//run Chrome in headless mode

        //initializing the driver with chrome options
        WebDriver driver = new ChromeDriver(options);
        //loop through the array list of zip codes

        int i;
        for (i=0; i<zipCodes.size(); i++){
            //navigate to the Weight Watchers homepage
            driver.navigate().to("https://www.weightwatchers.com/us/");

            //wait for 2 seconds to normalize the speed
            Thread.sleep(2000);

            //click on find a workshop link
            driver.findElements(By.xpath("//*[text()='Find a Workshop']")).get(0).click();

            Thread.sleep(2000);

            //click on In person link
            driver.findElement(By.xpath("//*[text()='In-Person']")).click();




            Thread.sleep(3000);

            //storing the locator a WebElement variable
            WebElement searchField = driver.findElement(By.xpath("//*[@id='location-search']"));

            //clear the search field
            searchField.clear();

            //enter the zipcode in the search field
            searchField.sendKeys(zipCodes.get(i).toString());

            //click on Search arrow
            driver.findElement(By.xpath("//*[contains(@class,'rightArrow')]")).click();

            Thread.sleep(3000);

            //storing the link  with common property as an ArrsayList of WebElements
            ArrayList<WebElement> studioLinks = new ArrayList<>(driver.findElements(By.xpath("//*[contains(@class,'linkContainer')]")));

            //call the scroll method by pixels method
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            //scrolling down by 400 pixels
            jse.executeScript("window.scrollBy(0,400)");
            //click on the first studio link by index
            studioLinks.get(0).click();
            Thread.sleep(2000);
            //capture and print out the entire address of the studio
            //WebElement studioAddressElement = driver.findElement(By.xpath("normalize-space(//*[@class='address-FnT8k'])"));
            //String studioAddress = studioAddressElement.getText();
            String studioAddress = driver.findElement(By.xpath("//*[@class='address-FnT8k']")).getText();
            System.out.println("The studio address for zipcode " + zipCodes.get(i) + " is: " + studioAddress);


            //sctoll into the web element of the table by scroll into view
            WebElement scheduleTable = driver.findElement(By.xpath("//*[@id='studioWorkshopSchedule']"));
            jse.executeScript("arguments[0].scrollIntoView(true);",scheduleTable);

            Thread.sleep(4000);
            //capture and print the entire table
            String tableText = driver.findElement(By.xpath("//*[contains(@class,'workshopSchedule')]")).getText();
            System.out.println("The workshop schedule for zipcode " + zipCodes.get(i) + " is: \n" + tableText);

        }//end of for loop
        //quit the driver
        driver.quit();
    }//end of main
}//end of class




//click on find a workshop link //*[text()='Find a Workshop'].get(0).click();
//click on In person link //*[text()='In-Person']
//enter the zipcode in the search field //*[@id='location-search']
//click on Search arrow //*[contains(@class,'rightArrow')]

//click on the first studio link //*[contains(@class,'linkUnderline')].get(0).click(); //*[contains(@class,'linkContainer')]
//print out the entire address of the studio //*[@class='address-FnT8k']
//scroll down and capture the entire table //*[@id='studioWorkshopSchedule'] ////*[contains(@class,'workshopSchedule')]