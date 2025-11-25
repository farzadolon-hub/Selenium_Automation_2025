package Action_Items_7;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Methods_Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

public class useCasePack1 extends Annotation_Methods {
    //test case 1 Varify that HSBC Retail Customer Are Able to compare plans.

    @Test
    public void comparePlans(Method method) throws InterruptedException {
        //navigate to HSBC home
        driver.navigate().to("https://www.us.hsbc.com/mobile-banking/");
       /*Design Steps/Description
Visit https://www.us.hsbc.com/mobile-banking/ on a Chrome browser.
Hover over on 'Banking' menu for 'products'
Click on 'Savings,
Scroll and click on 'Compare our savings accounts' button
Select multiple plans.
Click on "Compare our products" button.*\
        Static_Methods_Logger.mouseHover(driver,"//*[@data-menu='banking']","Banking Menu",logger);
        */
        //hover over on 'Banking' menu for 'products'
        Static_Methods_Logger.clickMethod(driver,"//*[@data-menu='banking']","Banking Menu",logger);
        //click on 'Savings

    }

}//end of class
