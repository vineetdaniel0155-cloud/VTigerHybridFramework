package com.vtiger.basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.vtiger.generic.assertionutility.AssertionUtility;
//import com.vtiger.generic.databaseutility.DataBaseUtility;
import com.vtiger.generic.fileutility.ExcelUtility;
import com.vtiger.generic.fileutility.FileUtility;
import com.vtiger.generic.webdriverutility.JavaUtility;
import com.vtiger.generic.webdriverutility.UtilityClassObject;
import com.vtiger.generic.webdriverutility.WebDriverUtility;
import com.vtiger.objectrepositoryutility.HomePage;
import com.vtiger.objectrepositoryutility.LoginPage;

public class BaseClass {

	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wLib = new WebDriverUtility();
	public AssertionUtility aLib = new AssertionUtility();
	
	public static WebDriver sdriver = null;
	public WebDriver driver = null;
	//public static WebDriver sdriver = null;

	@BeforeSuite(alwaysRun = true)
	public void configBS() {
		System.out.println("=== Connect to DB ===");
	}

	@Parameters("BROWSER")
	@BeforeClass(alwaysRun = true)
	public void configBC(@Optional String browser) throws Throwable {
	    String targetBrowser = browser;
	    if (targetBrowser == null || targetBrowser.isBlank()) {
	        targetBrowser = System.getProperty("browser");
	    }
	    if (targetBrowser == null || targetBrowser.isBlank()) {
	        targetBrowser = System.getenv("BROWSER");
	    }
	    if (targetBrowser == null || targetBrowser.isBlank()) {
	        targetBrowser = fLib.getDataFromPropertiesFile("browser");
	    }

	    if (targetBrowser.equalsIgnoreCase("chrome")) {
	        driver = new ChromeDriver();
	    } else if (targetBrowser.equalsIgnoreCase("firefox")) {
	        driver = new FirefoxDriver();
	    } else if (targetBrowser.equalsIgnoreCase("edge")) {
	        driver = new EdgeDriver();
	    } else {
	        driver = new ChromeDriver();
	    }

	    UtilityClassObject.setDriver(driver);
	}
	
	
	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable {
		String url = fLib.getDataFromPropertiesFile("url");
		String username = fLib.getDataFromPropertiesFile("username");
		String password = fLib.getDataFromPropertiesFile("password");

		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(url, username, password);
	}

	@AfterMethod(alwaysRun = true)
	public void configAM() {
		if (driver != null) {
			HomePage hp = new HomePage(driver);
			hp.logout();
		}
	}

	@AfterClass(alwaysRun = true)
	public void configAC() {
		if (driver != null) {
			driver.quit();
		}
		UtilityClassObject.driver.remove();
	}

	@AfterSuite(alwaysRun = true)
	public void configAS() {
		System.out.println("=== Close DB ===");
	}
}