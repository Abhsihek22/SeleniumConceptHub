package brokenlinkandsoftassertion;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinksWithSoftAssertion2 {

	public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,4500)");
		
		
		List<WebElement> links=driver.findElements(By.xpath("//div[contains(@class,'navFooterVerticalRow')]//ul//li//a"));
		 SoftAssert a =new SoftAssert();
		 for(WebElement link:links)
		 {
			 
			 String url=link.getAttribute("href");
			 
			 
	          HttpURLConnection conn = (HttpURLConnection) new URI(url).toURL().openConnection();
	          
	          conn.setRequestMethod("HEAD");
	          conn.connect();
	          
	          int respCode=conn.getResponseCode();
	          
	          System.out.println(respCode);
	          
	          a.assertTrue(respCode<400, "The link with text "+link.getText()+" is broken with code "+respCode);
			 
			 
			 
			 
			 
		 }
		a.assertAll();
		 
	}

}
