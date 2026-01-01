package obj.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConfigFileReader  {
	Properties pro;
	
	public ConfigFileReader() {
		try {
			File src=new File("D:\\SeleniumCompleteProgramm\\ObjectRepositries\\PropertiesFile\\config.property");
			FileInputStream fis=new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
		}catch (Exception e){
			System.out.println("Exception is..." + e.getMessage());
		}
	}

	public String getChromePath() {
		String path = pro.getProperty("ChromeDriver");
		return path;
	}
	public String getEdgePath() {
		String path = pro.getProperty("EdgeDriver");
		return path;
	}
	public String getFirefoxPath() {
		String path = pro.getProperty("FirefoxDriver");
		return path;
	}
	
	public String getAppURL() {
		String Url=pro.getProperty("baseUrl");
		return Url;
	}

	public String Uname() {
		String uname=pro.getProperty("Uname");
		return uname;
	}

	public String PWord() {
		String Pswd=pro.getProperty("Psd");
		return Pswd;
	}
	
	public String SignButton() {
		String button=pro.getProperty("SignIn");
		return button;
	}
	
	public String ExcelPat() {
		String EPath = pro.getProperty("ExcelPath");
		return EPath;
	}
}
