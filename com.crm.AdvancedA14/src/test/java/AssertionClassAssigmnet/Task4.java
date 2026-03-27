package AssertionClassAssigmnet;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.crm.BaseClass.DwsLogin;

public class Task4 extends DwsLogin {

    @Test
    public void footerLinksTest() throws InterruptedException {

        driver.get("https://demowebshop.tricentis.com/");

        String[] links = {"Facebook", "Twitter", "YouTube", "Google+"};

        for (String text : links) {

            int before = driver.getWindowHandles().size();

            driver.findElement(By.xpath("//a[text()='" + text + "']")).click();
            Thread.sleep(2000);

            int after = driver.getWindowHandles().size();

            Assert.assertTrue(after > before, text + " child window is not opened");

            System.out.println(text + " child window is opened");
        }
    }
}