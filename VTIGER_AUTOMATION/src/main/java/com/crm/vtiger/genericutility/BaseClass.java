package com.crm.vtiger.genericutility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.crm.vtiger.objectrepository.HomePage;
import com.crm.vtiger.objectrepository.LoginPage;

public class BaseClass {
	public FileUtility futil = new FileUtility();
	public WebDriverUtility wutil = new WebDriverUtility();
	public ExcelUtility eutil = new ExcelUtility();
	public JavaUtility jutil = new JavaUtility();// public(to access outside the package also)
	public static ExtentTest test;

	public static ExtentReports ereport;/*
										 * static (we want only one report while we run pom.xml inside how many test
										 * cases we have means only instance at a time)
										 */
	public static WebDriver driver;

	// public(to access outside the package also)
	@BeforeSuite
	public void reportConfiguration() {
		ExtentSparkReporter spark = new ExtentSparkReporter(
				"./HTML_reports/ExtentReport_" + jutil.getSystemTime() + ".html");
		ereport = new ExtentReports();
		ereport.attachReporter(spark);
	}

	@BeforeClass
	public void openBrowser() throws IOException {
		driver = new ChromeDriver();
		wutil.maximize(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// String URL = futil.getDataFromProperty("url"); we can create like this also
		// but waste of line of code
		driver.get(futil.getDataFromProperty("url"));// here use that URL(no need)
	}

	@BeforeMethod
	public void login() throws IOException {
		LoginPage lp = new LoginPage(driver);
		lp.getUserNameTextField().sendKeys(futil.getDataFromProperty("username"));
		lp.getPasswordTextField().sendKeys(futil.getDataFromProperty("password"));
		lp.getLoginButton().click();
	}

	@AfterMethod
	public void logout() {
		HomePage hp = new HomePage(driver);
		wutil.mouseHover(driver, hp.getProfileIcon());// hp.getprofileIcone is a element which act as 2nd argument
		hp.getSignOutLink().click();
	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}

	@AfterSuite
	public void reportBackup() {
		ereport.flush();
	}

}
