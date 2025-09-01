package Test.Recall;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class products {

	@Test
	public void demo() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String[] needProductName = {"Brocolli","Beetroot","Tomato"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		List<String> neededProducts = Arrays.asList(needProductName); 

		for (int i = 0; i < products.size(); i++) {
		    String productName = products.get(i).getText();
		    String formattedName = productName.split("-")[0].trim();

		    if (neededProducts.contains(formattedName)) {
		        driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
		    }
		}
		
		driver.findElement(By.className("cart-icon")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='PROCEED TO CHECKOUT']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@placeholder='Enter promo code']")));
		
		driver.findElement(By.xpath("//input[@placeholder='Enter promo code']")).sendKeys("Code");
		driver.findElement(By.className("promoBtn")).click();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("promoInfo")));
		System.out.println(driver.findElement(By.className("promoInfo")).getText());
		driver.findElement(By.xpath("//button[normalize-space()='Place Order']")).click();


		
		
		
}
}
