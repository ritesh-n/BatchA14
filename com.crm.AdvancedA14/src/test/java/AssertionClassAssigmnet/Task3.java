package AssertionClassAssigmnet;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

public class Task3 extends DwsLogin {

    @Test
    public void giftCardTest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.xpath("//a[contains(text(),'$25 Virtual Gift Card')]")).click();

        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("John");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("tomjerry1234@gmail.com");
        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("TomJerry");
        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("tomjerry1234@gmail.com");

        driver.findElement(By.id("add-to-cart-button-2")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("bar-notification")));
        driver.findElement(By.className("ico-cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@class='cart']")));
        List<WebElement> products = driver.findElements(By.xpath("//td[@class='product']/a[contains(text(),'Gift Card')]"));             
        Assert.assertTrue(products.size() > 0);

        driver.findElement(By.name("removefromcart")).click();

        driver.findElement(By.name("updatecart")).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//td[@class='product']/a[contains(text(),'Gift Card')]")));

        List<WebElement> updatedProducts = driver.findElements(By.xpath("//td[@class='product']/a[contains(text(),'Gift Card')]"));

        Assert.assertEquals(updatedProducts.size(), 0);
    }
}