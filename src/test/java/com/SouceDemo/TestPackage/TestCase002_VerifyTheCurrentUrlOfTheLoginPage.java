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
public class TestCase002_VerifyTheCurrentUrlOfTheLoginPage extends Base {
	private LoginPage loginPageVar;

	@Test
	public void testCase002_VerifyTheCurrentUrlOfTheLoginPage() throws IOException {

		loginPageVar = new LoginPage(driver);
		String actualUrlOfLoginPage = loginPageVar.pageCurrentUrl();
		log.info("Actual login page url : " + actualUrlOfLoginPage);
		String expectedUrlOfLoginPage = Utility.getData("url");
		log.info("Expected login page url : " + expectedUrlOfLoginPage);
		Assert.assertEquals(actualUrlOfLoginPage, expectedUrlOfLoginPage);
		log.info("Actual and expected login page url is same");
	}
}
