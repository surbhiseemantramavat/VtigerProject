package organizations;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.vtiger.genericutility.BaseClass;
import com.crm.vtiger.genericutility.ListenerUtility;
import com.crm.vtiger.objectrepository.HomePage;
import com.crm.vtiger.objectrepository.OrganizationsPage;
@Listeners(ListenerUtility.class)
public class TC_VT_013_Test extends BaseClass {
	@Test
	public void createOraganization() throws EncryptedDocumentException, IOException {
		HomePage hp= new HomePage(driver);
		hp.getOrganizationsLink().click();
		OrganizationsPage op= new OrganizationsPage(driver);
		op.getOrganizationIcon().click();
		int number = jutil.getRandomNumber();
		op.getOrganizationNameTextField().sendKeys(eutil.getStringDataFromExcel("Sheet1",1 ,2 )+number);
		op.getSaveButton().click();
		Assert.assertTrue(op.getHeaderText().isDisplayed());
		test.log(Status.PASS, "organization is created with mandatory field");
	}

}
