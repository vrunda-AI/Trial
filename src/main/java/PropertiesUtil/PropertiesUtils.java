package PropertiesUtil;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtils {
	public static String locatorFilePath = "\\src\\main\\resources\\propertiesFiles\\Locators.properties";
	public static String envDataFilePath = "\\src\\main\\resources\\propertiesFiles\\EnvData.properties";

	public static String getValueFromPropertiesFile(String filePath, String key) {

		// To load a file
		FileInputStream fis = null;
		String baseDir = System.getProperty("user.dir");
		try {
			fis = new FileInputStream(baseDir + filePath);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
//To read a loaded file
		Properties prop = new Properties();
		try {
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop.getProperty(key);
	}
}
