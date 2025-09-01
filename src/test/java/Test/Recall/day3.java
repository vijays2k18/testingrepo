package Test.Recall;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class day3 {

	@Test
	public void day3() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
//		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
//		driver.findElement(By.id("inputUsername")).sendKeys("vijays2k18@gmail.com");
//		driver.findElement(By.name("inputPassword")).sendKeys("123456");
//		driver.findElement(By.className("signInBtn")).click();
//		Thread.sleep(5000);
//		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
//		driver.findElement(By.linkText("Forgot your password?")).click();
//		Thread.sleep(4000);
//		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Vijay");
//		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("vijays2k18@gmail.com");
//		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("1234567890");
//		driver.findElement(By.xpath("//button[normalize-space()='Reset Login']")).click();
//		Thread.sleep(3000);
//		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Thread.sleep(3000);
//		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
//		Select select = new Select(dropdown);
//		select.selectByVisibleText("USD");
//		System.out.println(select.getFirstSelectedOption().getText());
//		select.selectByValue("AED");
//		System.out.println(select.getFirstSelectedOption().getText());
//		select.selectByIndex(0);
//		System.out.println(select.getFirstSelectedOption().getText());
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(3000);
		int i=1;
		while(i<5) {
			driver.findElement(By.id("hrefIncAdt")).click();
			i++;
		}
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
//		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[normalize-space()='Chennai (MAA)']")).click();

		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
		Thread.sleep(3000);
		
		
		
		
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for(WebElement option : options)
		{
			if(option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
		}
	}
	
}
