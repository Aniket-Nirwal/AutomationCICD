package seleniumProject.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{

		WebDriver driver;
		//Create a constructor to initialize the elements
		public CartPage(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		//Page Factory
		@FindBy(css=".cartSection h3")
		List<WebElement> cartProducts;
		
		@FindBy(css=".totalRow button")
		WebElement checkoutBtn;
		
//		 List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
//		 Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		
		public Boolean verifyProduct(String productName) {
			Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
			return match;
		}
		
		public CheckoutPage goToCheckout() {
//			driver.findElement(By.cssSelector(".totalRow button")).click();
			checkoutBtn.click();
			return new CheckoutPage(driver);
		}
	}


