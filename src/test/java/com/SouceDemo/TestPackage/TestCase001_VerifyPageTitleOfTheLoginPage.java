package com.SouceDemo.TestPackage;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.SouceDemo.BasePackage.Base;
import com.SouceDemo.PomPackage.LoginPage;
import com.SouceDemo.UtilityPackage.Utility;
import com.aventstack.extentreports.Status;

@Listeners(listeners.MyListeners.class)
public class TestCase001_VerifyPageTitleOfTheLoginPage extends Base {
	LoginPage loginPageVar;

	@Test
	public void testCase001_VerifyPageTitleOfTheLoginPage() throws IOException {

		loginPageVar = new LoginPage(driver);
		String actualLoginPageTitle = loginPageVar.pageTitle();
		log.info("Actual login page title : " + actualLoginPageTitle);
		String expectedLoginPageTitle = Utility.getData("loginPageTitleName");
		log.info("Expected login page title : " + expectedLoginPageTitle);
		Assert.assertEquals(actualLoginPageTitle, expectedLoginPageTitle);
		log.info("Actual and expected login page title is same");
	}
}
