package com.vtiger.orgtest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.vtiger.basetest.BaseClass;
import com.vtiger.generic.webdriverutility.UtilityClassObject;
import com.vtiger.objectrepositoryutility.CreatingNewOrganizationPage;
import com.vtiger.objectrepositoryutility.HomePage;
import com.vtiger.objectrepositoryutility.OrganizationInfoPage;
import com.vtiger.objectrepositoryutility.OrganizationsPage;

public class CreateOrgTest extends BaseClass {

	@Test(groups = "SmokeTest", retryAnalyzer = com.vtiger.generic.listenerutility.RetryAnalyzerImplementation.class)
	public void createOrgTest() throws Throwable {
		String orgName = eLib.getDataFromExcel("org", 1, 2) + "_" + jLib.getRandomNumber();

		HomePage hp = new HomePage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Organizations page");
		hp.getOrgLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Create new Organization: " + orgName);
		cnop.createOrg(orgName);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actHeader = oip.getHeaderMsg().getText();
		aLib.hardAssertTrue(actHeader.contains(orgName), "Header verified for: " + orgName);

		String actOrgName = oip.getOrgNameEdt().getText();
		aLib.softAssertEquals(actOrgName, orgName);
		aLib.assertAll();
	}
}