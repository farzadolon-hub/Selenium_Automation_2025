package Action_Items;

import org.openqa.selenium.WebDriver;

public class ActionItem_6 {
    public static void main(String[] args) throws InterruptedException {
        //calling the reusable method for chrome options with webdriver
        Reusable_Methods.Static_Methods.createChromeDriver(false,true,true);
        //navigate to state farm page
        WebDriver driver = Reusable_Methods.Static_Methods.createChromeDriver(false,true, true);
        driver.navigate().to("https://www.statefarm.com/");
        //click the product link and select homeowners frome dropdown menu
        Reusable_Methods.Static_Methods.selectByVisibleTextMethod(driver, "//*[@name='productName']","//*[@data-intent='Homeowners']", "product link");
        //enter a zipcocode
        Reusable_Methods.Static_Methods.sendKeysMethod(driver,"//*[@id='quote-main-zip-code-inputhomepage-quote']","33413","zipCode feild");
        //click on start a quote button
        Reusable_Methods.Static_Methods.clickMethod(driver, "//*[@id='quote-submit-buttonhomepage-quote']", "startAQuote Button");

       // Thread.sleep(6000);
        //call the switchTabMethod
        Reusable_Methods.Static_Methods.switchToTab(driver, 1, "New Tab");
        Thread.sleep(6000);
        //capture and printout the message
        String message = Reusable_Methods.Static_Methods.getTextMethod(driver,"//*[@class='-oneX-body--primary']", "No Quote Message");
        System.out.println("Error message is:  \n" + message);
    }//end of main
}//end of class
//navigate to statefarm homepage
//by selectByTextMethod click on product dropdown menu //*[@name='productName'] and select homeowners //*[@data-intent='Homeowners']
//enter zipcode //*[@id='quote-main-zip-code-inputhomepage-quote']"
//click on start a quote //*[@id='quote-submit-buttonhomepage-quote']
//call switch to tab method
//capture and print out the message "//*[@class='-oneX-body--primary']"