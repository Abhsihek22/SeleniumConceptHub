package countlinksandntabslogic;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class CountLinksAndnTabsLogic {
	
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		
		
		System.out.println(links.size());
		
		
		WebElement footerlink=driver.findElement(By.id("gf-BIG"));
		
		System.out.println(footerlink.findElements(By.tagName("a")).size());
		
		WebElement columndriver=footerlink.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());
		
		for(int i=0;i<columndriver.findElements(By.tagName("a")).size();i++)
		{
			String clickonlink=Keys.chord(Keys.CONTROL,Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);
			
			

		}
		
		
		
		Set<String> windowtitle=driver.getWindowHandles();
		Iterator<String> title=windowtitle.iterator();
		
		while(title.hasNext())
		{
			driver.switchTo().window(title.next());
			System.out.println(driver.getTitle());
		}
		
		driver.quit();
	}

	
	
}
