package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.pom.HomePagePom;
import com.crm.pom.LoginPom;

public class HomePageBase {
public static WebDriver driver;
	
	@BeforeClass
	public void precondition() throws EncryptedDocumentException, IOException {
		String browser=ReadFromProperties.readProperty("browser");
		String url=ReadFromProperties.readProperty("url");
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("safari")) {
			driver=new SafariDriver();
		}
		else {
			driver=new ChromeDriver();
			}
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.get(url);
		
	}
	
	@BeforeMethod
	public void login() throws EncryptedDocumentException, IOException {
		String username=ReadFromProperties.readProperty("username");
		String password=ReadFromProperties.readProperty("password");
		LoginPom log=new LoginPom(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.loginButton().click();
	}
	
	@BeforeMethod
	public void logout() {
		HomePagePom home=new HomePagePom(driver);
		home.Profile_icon().click();
		home.Logout().click();
	}
	@AfterClass
	public void postcondition() {
		driver.quit();
	}
	

}


