package countlinksandntabslogic;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,700)");
		
		
		WebElement footerlink=driver.findElement(By.xpath("//div[contains(@class,'navFooterVerticalRow')]"));
		System.out.println(footerlink.findElements(By.tagName("a")).size() );
		
		WebElement columnlink=driver.findElement(By.xpath("//div[contains(@class,'navFooterLinkCol')]/ul"));
	
		System.out.println(columnlink.findElements(By.tagName("a")).size() );
		
		List<WebElement> links=columnlink.findElements(By.tagName("a"));
		for(WebElement link:links)
		{
			
			String clicklinks=Keys.chord(Keys.CONTROL,Keys.ENTER);
			link.sendKeys(clicklinks);
		}
		
		Set<String>abc=driver.getWindowHandles();
		Iterator<String>it=abc.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
			
		}
		
		
	}

}
