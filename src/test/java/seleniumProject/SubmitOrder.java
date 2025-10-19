package seleniumProject;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumProject.TestComponents.BaseTest;
import seleniumProject.pageObject.CartPage;
import seleniumProject.pageObject.CheckoutPage;
import seleniumProject.pageObject.LandingPage;
import seleniumProject.pageObject.OrderPage;
import seleniumProject.pageObject.ProductCatalouge;
import seleniumProject.pageObject.SubmitPage;

public class SubmitOrder extends BaseTest{
	static String productName = "ZARA COAT 3";
	
	@Test(dataProvider= "getData", groups= {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws InterruptedException, IOException{
		ProductCatalouge productCatalouge = getLandingPage().Login(input.get("email"), input.get("password"));
		
		//Add explicit wait 
		productCatalouge.getProductList();

		//Iterate over each product and get the zara coat 3 product
		productCatalouge.getProduct(input.get("productName"));
			
		 //Click on add to cart button
		productCatalouge.addProductToCart(input.get("productName"));

		 //Click on cart button
		CartPage cartPage = productCatalouge.goToCartPage();
		 
		 //With stream check cart product matches with zara coat 3
		 //Verify the product on cart page
		 Boolean match = cartPage.verifyProduct(input.get("productName"));
		 Assert.assertTrue(match);
		 
		 //Click on checkout button
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		 
		//handling dropdown by actions
		checkoutPage.selectCountry("india");
		SubmitPage submitPage = checkoutPage.submitOrder();
		 
		String confirmText = submitPage.submitPageConfirmation();
		 Assert.assertEquals(confirmText, "THANKYOU FOR THE ORDER.");
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void verifyOrdersHistory() {
		ProductCatalouge productCatalouge = getLandingPage().Login("aniketNirwal@gmail.com", "AniketTesting@10");
		OrderPage orderPage = productCatalouge.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyOrderPage(productName));
	}
	

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String,String>> data = getJsonData(System.getProperty("user.dir") + "\\src\\test\\java\\seleniumProject\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)} };
	}
	
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] {{"aniketNirwal@gmail.com", "AniketTesting@10", "ZARA COAT 3"}, {"aniketNirwal@gmail.com","AniketTesting@10", "ADIDAS ORIGINAL"}};
//	}
//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "aniketNirwal@gmail.com");
//	map.put("password", "AniketTesting@10");
//	map.put("productName", "ZARA COAT 3");
//	
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "aniketN@gmail.com");
//	map1.put("password", "NewAccount@99");
//	map1.put("productName", "ADIDAS ORIGINAL");
	}




