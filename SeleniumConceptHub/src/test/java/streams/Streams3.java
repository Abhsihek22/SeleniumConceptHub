package streams;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



public class Streams3 {

	
@Test
public void StreamFilter()
{
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	driver.findElement(By.linkText("Top Deals")).click();
	driver.findElement(By.xpath("//tr/th[1]")).click();
	List<WebElement>names=driver.findElements(By.xpath("//tr/td[1]"));
	
	List<String>originalvalues=names.stream().map(s->s.getText()).collect(Collectors.toList());
	List<String>sortedvalues=originalvalues.stream().sorted().collect(Collectors.toList());
	
	Assert.assertTrue(originalvalues.equals(sortedvalues));
}

}

