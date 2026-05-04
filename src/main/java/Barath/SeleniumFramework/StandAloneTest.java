package Barath.SeleniumFramework;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Barath.SeleniumFramwork.Abstract.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;


public class StandAloneTest extends BaseTest{

@Test (dataProvider ="getData" , groups = {"Purchase"})

	public  void submitOrder(HashMap<String,String> input ) throws IOException {
		
		ProductCatalogue productCatlog = landingPage.loginApplication(input.get("email"), input.get("password"));
		List <WebElement> products = productCatlog.goToCatalogue();
		productCatlog.selectProduct(input.get("productName"));
		productCatlog.goToCart();
		
		List <WebElement> cartProducts =driver.findElements(By.cssSelector(".cartSection h3"));
		
		
		Boolean match = cartProducts.stream().anyMatch(product -> product.getText().equalsIgnoreCase(input.get("productName")));
		
		Assert.assertTrue(match);
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='button'][2]")));
		
		driver.findElement(By.xpath("//button[@type='button'][2]")).click();
		
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String confrmMessage =driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confrmMessage.equalsIgnoreCase("Thankyou for the order."));
				
		
	}
		
	@Test (dependsOnMethods={"submitOrder"})
	public void orderHistory(String ProductName )
	{
		
		ProductCatalogue productCatlog =landingPage.loginApplication("barathtest77@gmail.com", "Test@123");
		OrderPage orderpage = productCatlog.myOrders();
		Assert.assertTrue(orderpage.VerifyOrderDisplay(ProductName));
	}
	

	@DataProvider
	public Object[][] getData() throws IOException 	
	{
		
		List<HashMap<String, String>> data =getJsonData(System.getProperty("user.dir")+"/src/main/java/Barath/Selenium/data/Product.json");
		return new Object [] [] {{data.get(0)}, {data.get(1)}};
		
		//return new Object [] [] {{"barathtest77@gmail.com","Test@123" , "ZARA COAT 3"}, {"anshika@gmail.com" , "Iamking@000", "ADIDAS ORIGINAL"} };
		
	}

}
