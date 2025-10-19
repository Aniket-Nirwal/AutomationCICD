package seleniumProject;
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

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumProject.pageObject.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) {
		String productName = "ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client");
		
		LandingPage landingPage = new LandingPage(driver);
		WebElement userName  = driver.findElement(By.id("userEmail"));
		userName.sendKeys("aniketNirwal@gmail.com");
		
		WebElement password = driver.findElement(By.id("userPassword"));
		password.sendKeys("AniketTesting@10");
		
		driver.findElement(By.id("login")).click();
		
		//Add explicit wait 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		//Iterate over each product and get the zara coat 3 product
		 WebElement prod =products.stream()
				 .filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
			
		 //Click on add to cart button
		 prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		 wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		 
		 driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		 
		 List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		 
		 //With stream check cart product matches with zara coat 3
		 Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		 Assert.assertTrue(match);
		 
		 //Click on checkout button
		 driver.findElement(By.cssSelector(".totalRow button")).click();
		 
		//handling dropdown by actions
		 Actions action = new Actions(driver);
		 action.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "india").build().perform();
		 
		 driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		 driver.findElement(By.cssSelector(".action__submit")).click();
		 
		 String confirmText = driver.findElement(By.cssSelector(".hero-primary")).getText();
		 Assert.assertEquals(confirmText, "THANKYOU FOR THE ORDER.");
		 driver.close();
	}

	}


