package Test.Recall;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InvorkBrowser {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		
//		driver.get("https://rahulshettyacademy.com/locatorspractice/");
//		driver.manage().window().maximize();
//		driver.findElement(By.id("inputUsername")).sendKeys("vijays2k18@gmail.com");
//		driver.findElement(By.name("inputPassword")).sendKeys("Testing123");
//		driver.findElement(By.cssSelector(".signInBtn")).click();
//		Thread.sleep(3000);
//		System.out.println(driver.findElement(By.className("error")).getText());
//		driver.findElement(By.linkText("Forgot your password?")).click();
//		Thread.sleep(2000);
//		//<input type="text" placeholder="Name">
//		
//		driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("Vijay");
//		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("vijays2k18@gmail.com");
//		driver.findElement(By.cssSelector("input[placeholder='Phone Number']")).sendKeys("7604802468");
//		driver.findElement(By.className("reset-pwd-btn")).click();
//		Thread.sleep(2000);
//		//Please use temporary password 'rahulshettyacademy' to Login.
//		String actualName = driver.findElement(By.className("infoMsg")).getText();
//		String name = actualName.split("'")[1].trim();
//		driver.findElement(By.className("go-to-login-btn")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.id("inputUsername")).sendKeys("vijays2k18@gmail.com");
//		driver.findElement(By.name("inputPassword")).sendKeys(name);
//		driver.findElement(By.cssSelector(".signInBtn")).click();
//		
//		Thread.sleep(2000);
//		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		driver.manage().window().maximize();
//		WebElement element = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
//		Select dropdown = new Select(element);
//		dropdown.selectByVisibleText("USD");
//		Thread.sleep(2000);
//		System.out.println(dropdown.getFirstSelectedOption().getText());
//		dropdown.selectByValue("AED");
//		Thread.sleep(2000);
//		System.out.println(dropdown.getFirstSelectedOption().getText());
//		dropdown.selectByIndex(1);
//		System.out.println(dropdown.getFirstSelectedOption().getText());
//		Thread.sleep(2000);
//		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
//		driver.findElement(By.id("divpaxinfo")).click();
//		Thread.sleep(2000);
//		for(int i=1;i<5;i++) {
//			driver.findElement(By.id("hrefIncAdt")).click();
//		}
//			
//		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
//		
		Thread.sleep(2000);
//		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
//		driver.findElement(By.partialLinkText("Chennai")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']//a[@text='Bengaluru (BLR)']")).click();
//		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
//		Thread.sleep(2000);
//		List<WebElement> options =driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
//		for(WebElement option : options) {
//			if(option.getText().equalsIgnoreCase("india")) {
//				option.click();
//				break;
//			}
//		}
		//		driver.close();
		
//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		driver.manage().window().maximize();
//		driver.findElement(By.id("alertbtn")).click();
//		driver.switchTo().alert();
//		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().accept();
		
		
//		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
//		driver.manage().window().maximize();
//		String[] itemsNeededList = {"Brocolli","Tomato","Potato"};
//		Thread.sleep(2000);
//		List<WebElement> products  = driver.findElements(By.cssSelector("h4.product-name"));
//		for(int i=0;i<products.size();i++) {
//			String formatedname = products.get(i).getText();
//			// Brocolli - 1 Kg
//			String formatedName = formatedname.split("-")[0].trim();
//			System.out.println(formatedName);
//			
//			List acturalformatedName = Arrays.asList(itemsNeededList);
//			if(acturalformatedName.contains(formatedName))
//			{
//				driver.findElements(By.className("product-action")).get(i).click();
//			}
//				
//		}
//		driver.findElement(By.className("cart-icon")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.className("action-block")).click();
//		// promoCode
//		Thread.sleep(2000);
//		driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
//		driver.findElement(By.className("promoBtn")).click();
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoInfo")));
//		System.out.println(driver.findElement(By.className("promoInfo")).getText());
//		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
//		Thread.sleep(3000);
//		WebElement element = driver.findElement(By.xpath("//div[@class='wrapperTwo']//div//select"));
//		Select select = new Select(element);
//		select.selectByVisibleText("India");
//		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
//		driver.findElement(By.xpath("//button[normalize-space()='Proceed']")).click();
//		System.out.println(
//				driver.findElement
//				(By.xpath("//span[contains(text(),'Thank you, your order has been placed successfully')]"))
//				.getText());
//		driver.close(); 

//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		Actions a = new Actions(driver);
//		Thread.sleep(2000);
//		a.moveToElement(driver.findElement(By.xpath("//div[@id='nav-link-accountList']//a[contains(@class,'nav-progressive-attribute')]"))).build().perform();
//		WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
//
//		a.moveToElement(searchBox)
//		 .click()
//		 .keyDown(Keys.SHIFT)
//		 .sendKeys("hello")
//		 .build()
//		 .perform();
//		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//a[contains(text(),'Free Access to InterviewQues/ResumeAssistance/Mate')]")).click();
//		Set<String> windows = driver.getWindowHandles();	
//		Iterator<String> it = windows.iterator();
//		String parentId = it.next();
//		String childId = it.next();
//		driver.switchTo().window(childId);
//		Thread.sleep(3000);
//		System.out.println(driver.findElement(By.xpath("//p[@class='im-para red']")).getText());
//		String pass = driver.findElement(By.xpath("//p[@class='im-para red']")).getText();
//		driver.close();
//		driver.switchTo().window(parentId);
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		// Example text: "Please email us at mentor@rahulshettyacademy.com with below template to receive response"
//		String email = pass.split("at")[1].trim().split(" ")[0]; // Gets "mentor@rahulshettyacademy.com"
//		String domain = email.split("@")[1].split("\\.")[0];     // Gets "rahulshettyacademy"
//		System.out.println(domain); 
//		driver.findElement(By.id("username")).sendKeys(domain);
//		Thread.sleep(2000);
//		driver.findElement(By.id("password")).sendKeys("learning");
//		driver.findElement(By.id("signInBtn")).click();
//		System.out.println("sucess");
//		driver.close();
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		String url = driver.findElement(By.xpath("//a[normalize-space()='Broken Link']")).getAttribute("href");
		
		HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
		connection.setRequestMethod("HEAD"
				+ ""
				+ "");
		connection.connect();
		int requestCode = connection.getResponseCode();
		System.out.println(requestCode);
//		System.out.println(driver.findElements(By.tagName("a")).size());
//		
//		WebElement footerDriver = driver.findElement(By.id("gf-BIG"));
//		System.out.println(footerDriver.findElements(By.tagName("a")).size());
//		
//		for(int i=0;i<footerDriver.findElements(By.tagName("a")).size();i++) {
//			
//			String clickonTab = Keys.chord(Keys.CONTROL,Keys.ENTER);
//			footerDriver.findElements(By.tagName("a")).get(i).sendKeys(clickonTab);			
//			}
//		Set<String> windows = driver.getWindowHandles();
//		Iterator<String> it  = windows.iterator();
//		while(it.hasNext()){
//				driver.switchTo().window(it.next());
//				System.out.println(driver.getTitle());
//		}
//	
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0, 500)");
//		Thread.sleep(2000);
//		js.executeScript("document.querySelector('.tableFixHead').scrollTop = 5000");
//		
//		List<WebElement> values = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
//		
//		int sum=0;
//		for(int i=0;i<values.size();i++)
//		{
//			sum = sum + Integer.parseInt(values.get(i).getText());
//		}
//		System.out.println(sum);
//		ChromeOptions options = new ChromeOptions();
//		options.setAcceptInsecureCerts(true);
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver(options);
//		driver.get("https://google.com/");
//		driver.manage().window().maximize();
//		
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(src, new File("C:\\Users\\Staff\\Desktop\\Screenshot\\image.jpg"));
	}

	// alertbtn
	

	
}
