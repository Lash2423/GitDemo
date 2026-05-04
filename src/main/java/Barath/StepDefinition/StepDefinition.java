package Barath.StepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import Barath.SeleniumFramework.LandingPage;
import Barath.SeleniumFramework.ProductCatalogue;
import Barath.SeleniumFramwork.Abstract.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseTest {
	public LandingPage landingPage;
	public ProductCatalogue productCatlog;
	@Given("I landed on Ecomerce Page")
	public void I_landed_on_Ecomerce_page() throws IOException
	{
		 landingPage =lauchApplication();
		
	}
	
	@Given("^Login with username (.+) and password (.+)$")
	public void login_with_username_and_password(String username, String password)
	{
		productCatlog = landingPage.loginApplication(username, password);
	}
	

	@When("^Adding product (.+) to the cart$")
	public void adding_Product_To_Cart(String productName)
	{
		List <WebElement> products = productCatlog.goToCatalogue();
		productCatlog.selectProduct(productName);
		productCatlog.goToCart();
	}
	
	@And ("^Checkout (.+) and submit order$")
	public void checkout_Product_And_Submit_Order(String productName)
	{
List <WebElement> cartProducts =driver.findElements(By.cssSelector(".cartSection h3"));
		
		
		Boolean match = cartProducts.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		
		Assert.assertTrue(match);
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='button'][2]")));
		
		driver.findElement(By.xpath("//button[@type='button'][2]")).click();
		
		driver.findElement(By.cssSelector(".action__submit")).click();
		
	}
	
	@Then ("string} message is displayed on confirmation page")
	public void check_message_dsiplayed_on_confirmation_page(String string)
	{
		
		String confrmMessage =driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confrmMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	
}
