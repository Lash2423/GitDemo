package Barath.SeleniumFramework;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Barath.SeleniumFramwork.Abstract.AbstractComponenet;

public class OrderPage extends AbstractComponenet{
WebDriver driver;

@FindBy (css="tr td:nth-child(3)")
public List<WebElement> orderListProductName;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	public Boolean VerifyOrderDisplay(String ProductName) {
		
		Boolean match =orderListProductName.stream().anyMatch(product -> product.getText().equalsIgnoreCase(ProductName));
		return match;
				
	}

}
