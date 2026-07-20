package utils;

//import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	Properties prop;
	public ConfigReader() {
		try {
			//FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+ "/src/test/resources/config/config.properties");
			InputStream is = getClass().getClassLoader().getResourceAsStream("config/config.properties");
			prop = new Properties();
			prop.load(is);
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public String getProperty(String key) {
		return prop.getProperty(key);
	}
}
