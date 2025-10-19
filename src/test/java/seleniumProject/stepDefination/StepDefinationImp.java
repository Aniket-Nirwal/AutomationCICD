package seleniumProject.stepDefination;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import seleniumProject.TestComponents.BaseTest;
import seleniumProject.pageObject.CartPage;
import seleniumProject.pageObject.CheckoutPage;
import seleniumProject.pageObject.LandingPage;
import seleniumProject.pageObject.ProductCatalouge;
import seleniumProject.pageObject.SubmitPage;

public class StepDefinationImp extends BaseTest{
	public LandingPage landingPage;
	public ProductCatalouge productCatalouge;
	public SubmitPage submitPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landedn_Ecom_Page() throws IOException {
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with (.+) and (.+)$")
	public void logged_in_with_username_password(String userName, String password) {
		productCatalouge = landingPage.Login(userName, password);
	}
	
	@When("Add (.+) to the cart")
	public void add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalouge.getProductList();
		productCatalouge.addProductToCart(productName);
	}
	@When("^Checkout (.+) and submit Order$")
	public void checkout_submit_order(String productName) {
		 //Click on cart button
		CartPage cartPage = productCatalouge.goToCartPage();
		 
		 //With stream check cart product matches with zara coat 3
		 //Verify the product on cart page
		 Boolean match = cartPage.verifyProduct(productName);
		 Assert.assertTrue(match);
		 
		 //Click on checkout button
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		 
		//handling dropdown by actions
		checkoutPage.selectCountry("india");
		submitPage = checkoutPage.submitOrder();
	}
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string) {
		String confirmText = submitPage.submitPageConfirmation();
		 Assert.assertEquals(confirmText, string);
	}
}
