package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import library.browser;
import pages.LoginPage;

public class LoginTestcase extends browser{
	
	
	@Test
	public void ValidTestLogin()
	{
		 // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Perform login
        loginPage.login("tomsmith", "SuperSecretPassword!");

        // Verify success message
        String message = loginPage.getFlashMessage();
        Assert.assertTrue(message.contains("You logged into a secure area!"));
	}

	


}
