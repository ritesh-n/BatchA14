package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DyanmicDataDrivenTesting {
	@DataProvider(name = "dwslogin")
	public Object[][] sender() throws EncryptedDocumentException, IOException {
		Object[][] obj = new Object[3][2];
		FileInputStream file = new FileInputStream("C:\\Users\\Nilesh\\Downloads\\Untitled spreadsheet.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet sheet =  wb.getSheet("Sheet1");
		int row = sheet.getPhysicalNumberOfRows();
		int colom = sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row + "====" + colom);
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < colom; j++) {
				obj[i][j] = sheet.getRow(i).getCell(j).toString();
			}

		}
		return obj;
	}

	@Test(dataProvider = "dwslogin")
	public void reciever(String username, String password) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.cssSelector("[id='Email']")).sendKeys(username);
		driver.findElement(By.cssSelector("[id='Password']")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		driver.close();
	}

}
