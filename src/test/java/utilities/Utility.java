package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Utility {
	
	public static String getPropertyFileData(String dataName) throws IOException {
		Properties  prop = new Properties();
		FileInputStream ips = new FileInputStream(new File(System.getProperty("user.dir")+File.separator+"Log"+File.separator+"config.properties")); 
		prop.load(ips);
		
		return prop.getProperty(dataName);
	} 
	
	public static String setPropertyFileData(String dataName) throws IOException {
		Properties  prop = new Properties();
		FileOutputStream ips = new FileOutputStream(System.getProperty("user.dir")+File.separator+"Log"+File.separator+"config.properties",true); 
		return (String) prop.setProperty("browser", dataName);
	} 

}
	