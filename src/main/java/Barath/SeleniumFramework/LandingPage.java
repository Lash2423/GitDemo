package Barath.SeleniumFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Barath.SeleniumFramwork.Abstract.AbstractComponenet;

public class LandingPage extends AbstractComponenet {
	WebDriver driver;
	
	
	public LandingPage (WebDriver driver) {
		super (driver);
		this.driver = driver;	
		PageFactory.initElements(driver, this);
}
	
	@FindBy (id="userEmail")
	WebElement userEmail;
	
	@FindBy (id="userPassword")
	WebElement passWrod;
	
	@FindBy (id="login")
	WebElement login;
	
	@FindBy (css="[class*='flyInOut']")
	WebElement errortoastlogin;
	
	By errorloginmsg = By.cssSelector("[class*='flyInOut']");
	
	
	public ProductCatalogue loginApplication(String email, String loginPassword)
	{
		userEmail.sendKeys(email);
		passWrod.sendKeys(loginPassword);
		login.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}
	public String getErrorMessage ()
	
	{
		waitForElementToAppear(errorloginmsg);
		return errortoastlogin.getText();
	}
	
	public void goTo ()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

}
