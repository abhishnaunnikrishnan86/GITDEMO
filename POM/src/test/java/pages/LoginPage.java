package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Locators
	
		private By usernameField = By.id("username");
	    private By passwordField = By.id("password");
	    private By loginButton = By.cssSelector("button.radius");
	    private By flashMessage = By.id("flash");
	    
	//Actions
	    
	    public void enterUsername(String username) {
	        driver.findElement(usernameField).sendKeys(username);
	    }
	    
	    public void enterPassword(String password) {
	        driver.findElement(passwordField).sendKeys(password);
	    }

	    public void clickLogin() {
	        driver.findElement(loginButton).click();
	    }

	    public String getFlashMessage() {
	        return driver.findElement(flashMessage).getText();
	    }
	    public void login(String username, String password) {
	        enterUsername(username);
	        enterPassword(password);
	        clickLogin();
	    }

}
