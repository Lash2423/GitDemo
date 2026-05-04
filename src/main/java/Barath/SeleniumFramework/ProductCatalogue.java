package Barath.SeleniumFramework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Barath.SeleniumFramwork.Abstract.AbstractComponenet;

public class ProductCatalogue extends AbstractComponenet{
	WebDriver driver;
	
	
	public ProductCatalogue (WebDriver driver) {
		super (driver);
		this.driver = driver;	
		PageFactory.initElements(driver, this);
}
	// List <WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy (css=".mb-3")
	List <WebElement> products;
	@FindBy (css=".ng-animating")
	WebElement loadingIcon;
	

	
	By productList1 = By.cssSelector(".mb-3");
	By productNameLabel = By.cssSelector("b");
	By addToCartBtn = By.cssSelector(".btn:last-of-type");
	By toast = By.cssSelector("#toast-container");
	
	public List <WebElement>  goToCatalogue() {
		
		waitForElementToAppear(productList1);
		return products;
	}
	
	public WebElement getProductByName (String productName) {
		
		WebElement prod = products.stream().filter(product->
		product.findElement(productNameLabel).getText().equals(productName)).findFirst().orElse(null);
		return prod;
		
	}
	
	public void selectProduct(String productName)
	{
		WebElement prod =getProductByName(productName);
		prod.findElement(addToCartBtn).click();
		waitForElementToAppear(toast);
		waitForElementToDisAppear(loadingIcon);
		
		
	}
	public void getProductFrmOrdersList()
	{
		
		
	}
}


