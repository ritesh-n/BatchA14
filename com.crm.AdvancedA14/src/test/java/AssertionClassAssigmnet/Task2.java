package AssertionClassAssigmnet;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

public class Task2 extends DwsLogin {

    @Test
    public void main1() {    
        driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click(); 
        List<WebElement> addToCartButtons = driver.findElements(By.xpath("//input[@value='Add to cart']"));      
        for (int i = 0; i < 3; i++) {
            addToCartButtons.get(i).click();
        }
        driver.findElement(By.className("ico-cart")).click();
        List<WebElement> rows = driver.findElements(By.xpath("//table[@class='cart']//tr[contains(@class,'cart-item-row')]"));
        double maxPrice = 0;
        WebElement maxRow = null; 
        for (WebElement row : rows) {
            String priceText = row.findElement(By.xpath(".//span[@class='product-unit-price']")).getText().replace("$", "").trim();
            double price = Double.parseDouble(priceText);
            if (price > maxPrice) {
                maxPrice = price;
                maxRow = row;
            }
        }
        System.out.println("Highest Price Product: " + maxPrice);
        maxRow.findElement(By.name("removefromcart")).click();
        driver.findElement(By.name("updatecart")).click();        
        List<WebElement> updatedRows = driver.findElements(By.xpath("//table[@class='cart']//tr[contains(@class,'cart-item-row')]"));
        boolean productStillPresent = false;
        for (WebElement row : updatedRows) {
            String priceText = row.findElement(By.xpath(".//span[@class='product-unit-price']")).getText().replace("$", "").trim();
            if (Double.parseDouble(priceText) == maxPrice) {
                productStillPresent = true;
                break;
            }
        }     
        Assert.assertFalse(productStillPresent, "Highest price product NOT removed");
        System.out.println(" Only highest price product removed successfully");
    }
}