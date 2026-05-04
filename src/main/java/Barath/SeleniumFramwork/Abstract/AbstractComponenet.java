package Barath.SeleniumFramwork.Abstract;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Barath.SeleniumFramework.OrderPage;

public class AbstractComponenet {
	WebDriver driver;
	
	@FindBy (css= "[routerlink*='cart']")
	WebElement cartLink;
	
	@FindBy (css="[routerlink*='myorders']")
	WebElement orderlink;
	
	
	public AbstractComponenet(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void waitForElementToAppear (By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver ,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForElementToDisAppear (WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver ,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	public void goToCart()
	{
		cartLink.click();
	}
	
	public OrderPage myOrders()
	{
		orderlink.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
		
	}
	
}
