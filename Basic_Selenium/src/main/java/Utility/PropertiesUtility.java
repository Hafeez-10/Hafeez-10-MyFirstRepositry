package Utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertiesUtility {

	public String getProperties(String key) throws Exception {
		
		FileInputStream fis=new FileInputStream("./configAppData/Pratice_Task.properties");
		
		Properties prop=new Properties();
		
		prop.load(fis);
		
		String data=prop.getProperty(key);
		
		return data;
	}
	
}
