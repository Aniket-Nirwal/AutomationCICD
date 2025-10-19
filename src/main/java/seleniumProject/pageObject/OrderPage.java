package seleniumProject.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{

		WebDriver driver;
		//Create a constructor to initialize the elements
		public OrderPage(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		//Page Factory
		@FindBy(css="tr td:nth-child(3)")
		List<WebElement> orderProducts;
		
//		 List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
//		 Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		
		public Boolean verifyOrderPage(String productName) {
			Boolean match = orderProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
			return match;
		}
	}


