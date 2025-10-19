package seleniumProject.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumProject.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{

		WebDriver driver;
		//Create a constructor to initialize the elements
		public LandingPage(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
//		WebElement userName  = driver.findElement(By.id("userEmail"));
		
		//Page Factory
		@FindBy(id="userEmail")
		WebElement userName;
		
		@FindBy(id="userPassword")
		WebElement password;
		
		@FindBy(id="login")
		WebElement loginBtn;
		
//		.ng-tns-c4-13.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
		@FindBy(css="[class*='flyInOut']")
		WebElement errorMessage;
		
		public ProductCatalouge Login(String userEmail, String userPassword) {
			userName.sendKeys(userEmail);
			password.sendKeys(userPassword);
			loginBtn.click();
			ProductCatalouge  productCatalouge = new ProductCatalouge(driver);
			return productCatalouge;
		}
		
		public String verifyErrorMesssage() {
			waitWebElementToAppear(errorMessage);
			return errorMessage.getText();
		}
		
		public void goTo() {
			driver.get("https://rahulshettyacademy.com/client");
		}
	}


