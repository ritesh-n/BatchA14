package DataDrivenTesting;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class PackageConfigurationFile {
@Test
	public void properties() throws IOException
	{
		// step 1 :Create object for properties
		Properties pro = new Properties();
		//step 2: Create Stream
		FileInputStream file = new FileInputStream(".//src/test/java/DataDrivenTesting/configuraationfile.properties");
		//step 3: load inside properties
		pro.load(file);
		//step 4: read data
		String browser = pro.getProperty("browser");
		System.out.println(browser);
		String url = pro.getProperty("url");
		System.out.println(url);
		String username = pro.getProperty("username");
		System.out.println(username);
		String password = pro.getProperty("password");
		
		System.out.println(password);
		
	}
}
