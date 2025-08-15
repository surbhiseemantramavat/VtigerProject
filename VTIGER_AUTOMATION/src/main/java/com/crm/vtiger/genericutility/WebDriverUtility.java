package com.crm.vtiger.genericutility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

/**
 * @author Surbhi
 */
public class WebDriverUtility {
	/**
	 * This method will maximize the window
	 * 
	 * @param driver
	 */
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}

	/**
	 * This method will minimize the window
	 * 
	 * @param driver
	 */
	public void minimize(WebDriver driver) {
		driver.manage().window().minimize();
	}

	/**
	 * This method will fullscreen the window
	 * 
	 * @param driver
	 */
	public void fullscreen(WebDriver driver) {
		driver.manage().window().fullscreen();
	}

	/**
	 * This method will used for mouse hover to an element
	 * 
	 * @param driver
	 * @param element
	 */
	public void mouseHover(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}

	/**
	 * This method will be used for mouse hover to an element by offset
	 * 
	 * @param driver
	 * @param element
	 */
	public void mouseHoverByOffset(WebDriver driver, int x, int y) {
		Actions act = new Actions(driver);
		act.moveByOffset(x, y).perform();
	}

	/**
	 * This method will used for scroll to element to an element
	 * 
	 * @param driver
	 * @param element
	 */
	public void scrollToElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element).perform();
	}

	/**
	 * This method will used to scrollByAmount
	 * 
	 * @param driver
	 * @param x
	 * @param y
	 */
	public void scrollByAmount(WebDriver driver, int x, int y) {
		Actions act = new Actions(driver);
		act.scrollByAmount(x, y).perform();
	}

	/**
	 * This method will used to right click
	 * 
	 * @param driver
	 */
	public void rightClick(WebDriver driver) {
		Actions act = new Actions(driver);
		act.contextClick().perform();
	}

	/**
	 * This method will used to right click on element
	 * 
	 * @param driver
	 * @param element
	 */
	public void rightClickToElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}

	/**
	 * This method will used to double click
	 * 
	 * @param driver
	 */
	public void doubleClick(WebDriver driver) {
		Actions act = new Actions(driver);
		act.doubleClick().perform();
	}

	/**
	 * This method will used to double click on element
	 * 
	 * @param driver
	 */
	public void doubleClickOnElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}

	/**
	 * This method will used for click and hold
	 * 
	 * @param driver
	 */
	public void clickAndaHold(WebDriver driver) {
		Actions act = new Actions(driver);
		act.clickAndHold().perform();
	}

	/**
	 * This method will used for click and hold on element
	 * 
	 * @param driver
	 * @param element
	 */
	public void clickAndaholdOnElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.clickAndHold(element).perform();
	}

	/**
	 * This method is used for Select DropDown of that Particular Element with the help of Index of that Element  
	 * @param element
	 * @param index
	 */
	public void selectDropdown(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	/**
	 * This method is used for Select DropDown of that Particular Element with the help of Value of that Element
	 * @param element
	 * @param value
	 */
	public void selectDropdown(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	/**
	 * This method is used for Select DropDown of that Particular Element with the help of Contain text of that Element
	 * @param text
	 * @param element
	 */
	public void selectDropdown(String text, WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}

	/**
	 * This method is used for switching to frame with the help of Index of that Frame
	 * @param driver
	 * @param index
	 */
	public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	/**
	 * This method is used for switching to frame with the help of NameOrId of that Frame
	 * @param driver
	 * @param nameOdId
	 */
	public void switchToFrame(WebDriver driver, String nameOdId) {
		driver.switchTo().frame(nameOdId);
	}

	/**
	 * This method is used for switching to frame with the help of Element of that Frame
	 * @param driver
	 * @param element
	 */
	public void switchToFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}

	/**
	 * This method is used for switching to Alert Popup and perform action acc. to the caller like(accept,dismiss,getText)
	 * @param driver
	 * @return
	 */
	public Alert switchToAlert(WebDriver driver) {
		return driver.switchTo().alert();
	}

	/**
	 * This method is used for Taking the Screenshot of real time with the help of JavaUtility(getSystemTime)
	 * @param driver
	 * @throws IOException
	 */
	public void getPhoto(WebDriver driver) throws IOException {
		JavaUtility jutil = new JavaUtility();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/" + jutil.getSystemTime() + ".png");
		FileHandler.copy(temp, dest);
	}

	/**
	 * This method is used for switching to Window according to URL of that window if matches Caller perform the Actions
	 * @param driver
	 * @param expUrl
	 */
	public void switchToWindow(WebDriver driver, String expUrl) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for (String id : allWindowIds) {
			driver.switchTo().window(id);
			// String actUrl = driver.getCurrentUrl();
			if (driver.getCurrentUrl().contains(expUrl)) {
				break;
			}

		}
	}

	/**
	 * This method is used for switching to Window according to Title
	 * 
	 *  of that window if matches Caller perform the Actions
	 * @param epeTitle
	 * @param driver
	 */
	public void switchToWindow(String epeTitle, WebDriver driver) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for (String id : allWindowIds) {
			driver.switchTo().window(id);
			// String actUrl = driver.getTitle();
			if (driver.getTitle().contains(epeTitle)) { // or we can give getTitle direct also to save the line
				break;
			}
		}
	}
}
