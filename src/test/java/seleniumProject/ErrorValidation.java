package seleniumProject;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumProject.TestComponents.BaseTest;
import seleniumProject.pageObject.CartPage;
import seleniumProject.pageObject.CheckoutPage;
import seleniumProject.pageObject.LandingPage;
import seleniumProject.pageObject.ProductCatalouge;
import seleniumProject.pageObject.SubmitPage;

public class ErrorValidation extends BaseTest{

	@Test(groups = {"ErrorHandling"})
	public void LoginValidation() throws InterruptedException, IOException{
		getLandingPage().Login("aniketNirwal@gmail.com", "AniketTestin10");
		Assert.assertEquals("Incorrect email password.", getLandingPage().verifyErrorMesssage());		
	}
	
	@Test
	public void ProductErrorValidation() throws InterruptedException {
		String productName = "ZARA COAT 3";		
		ProductCatalouge productCatalouge = getLandingPage().Login("aniketN@gmail.com", "NewAccount@99");		
		//Add explicit wait 
		productCatalouge.getProductList();
		//Iterate over each product and get the zara coat 3 product
		productCatalouge.getProduct(productName);			
		 //Click on add to cart button
		productCatalouge.addProductToCart(productName);
		 //Click on cart button
		CartPage cartPage = productCatalouge.goToCartPage();		 
		 //With stream check cart product matches with zara coat 3
		 //Verify the product on cart page
		 Boolean match = cartPage.verifyProduct("ZARA COAT");
		 Assert.assertTrue(match);
	}

	}


