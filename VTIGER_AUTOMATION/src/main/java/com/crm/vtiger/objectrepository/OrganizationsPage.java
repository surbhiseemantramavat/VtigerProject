package com.crm.vtiger.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement organizationIcon;
	@FindBy(name = "accountname")
	private WebElement organizationNameTextField;
	@FindBy(xpath = "(//input[@name='button'])[1]")
	private WebElement saveButton;
	@FindBy(xpath = "//span[@class='dvHeaderText']")
	private WebElement headerText;

	public OrganizationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrganizationIcon() {
		return organizationIcon;
	}

	public WebElement getOrganizationNameTextField() {
		return organizationNameTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getHeaderText() {
		return headerText;
	}
	

}
