package AssertionClassAssigmnet;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.crm.BaseClass.DwsLogin;

public class Task5 extends DwsLogin {

    @Test
    public void giftCardTest() throws InterruptedException {

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Gift Cards")).click();
        
        driver.findElement(By.linkText("$5 Virtual Gift Card")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("giftcard_1_RecipientName")).sendKeys("TOM");
        driver.findElement(By.id("giftcard_1_RecipientEmail")).sendKeys("tomjerry1234@gmail.com");
        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        
        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("TOM");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("tomjerry1234@gmail.com");
        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);

        driver.findElement(By.linkText("$50 Physical Gift Card")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("giftcard_3_RecipientName")).sendKeys("TOM");
        driver.findElement(By.id("giftcard_3_SenderName")).sendKeys("Tom");
        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);

        driver.findElement(By.linkText("$100 Physical Gift Card")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("giftcard_4_RecipientName")).sendKeys("TOM");
        driver.findElement(By.id("giftcard_4_SenderName")).sendKeys("TOM");
        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Shopping cart")).click();

        int items = driver.findElements(By.xpath("//table[@class='cart']//tbody/tr")).size();
        Assert.assertTrue(items > 0);

        driver.findElement(By.name("removefromcart")).click();
        driver.findElement(By.name("updatecart")).click();
    }
}