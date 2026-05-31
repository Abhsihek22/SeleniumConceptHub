package actionclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebElement move = driver.findElement(By.xpath("//div[@id='nav-link-accountList']")); 

		WebElement search = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));

		Actions a = new Actions(driver);

		a.moveToElement(move).build().perform();
		a.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("iphone").keyUp(Keys.SHIFT).sendKeys("17 pro max").build().perform();
		
//		a.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("iphone").keyUp(Keys.SHIFT).sendKeys("17").build().perform();
//		a.sendKeys(args)

	}

}
