package stepDefinationTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Reader;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pomClass.LoginPageClass;
import utilities.Utility;

public class Base {
	
	public static WebDriver driver;
	public LoginPageClass loginObj;
	public static Logger log;
	public static String browserName;
	
	@BeforeClass
	@Parameters("browserName")

	public void beforeSetup(String browser) throws IOException {
		
		Properties  prop = new Properties();
		FileOutputStream ips = new FileOutputStream(System.getProperty("user.dir")+File.separator+"Log"+File.separator+"config.properties",true); 
		 prop.setProperty("browser", browser);
		 
		 prop.store(ips, "done");
	
	}
	
	
	
	
	
	
	

}
