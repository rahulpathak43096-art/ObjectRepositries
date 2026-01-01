package ObjectRepoDemo;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import obj.Utility.ConfigFileReader;

public class ObjTestDemo {
	private static final String List = null;

	@Test
	public void ConfigRead() throws Exception {
	    ConfigFileReader config = new ConfigFileReader();
	
	    FileInputStream fis = new FileInputStream(config.ExcelPat());
	    XSSFWorkbook wb = new XSSFWorkbook(fis);
	    XSSFSheet sheet = wb.getSheetAt(0);
	    String UserName = sheet.getRow(0).getCell(0).getStringCellValue();
	    String Password = sheet.getRow(0).getCell(1).getStringCellValue();
	    wb.close();
	    fis.close();
	    String[] browsers = {"chrome", "edge", "firefox"};
	    for (String browser : browsers) {
	        WebDriver driver;
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        }
	        else if (browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();
	        }
	        else {
	            driver = new FirefoxDriver();
	        }
	        driver.get(config.getAppURL());
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.findElement(By.id(config.Uname())).sendKeys(UserName);
	        driver.findElement(By.id(config.PWord())).sendKeys(Password);
	        Thread.sleep(2000);
	        driver.findElement(By.xpath(config.SignButton())).click();
	        Thread.sleep(3000);
	        driver.quit();
	    }
	}


}
