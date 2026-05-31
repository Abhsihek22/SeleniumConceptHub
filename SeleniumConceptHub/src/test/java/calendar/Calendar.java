package calendar;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Calendar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String Month="June";
		String Date="24";
		String Year="2026";
		String [] expectedlist= {Month,Date,Year};
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize(); 
		
		driver.findElement(By.xpath("//div[@class='react-date-picker__inputGroup']")).click();
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		//driver.findElement(By.xpath("//div[@class='react-calendar__navigation']/button[@class='react-calendar__navigation__label']")).click();
		driver.findElement(By.xpath("//button[text()='"+Year+"']")).click();
		driver.findElements(By.xpath("//button[@class='react-calendar__tile react-calendar__year-view__months__month']")).get(Integer.parseInt(Month)-1).click();
		driver.findElement(By.xpath("//abbr[text()='"+Date+"']")).click();
		
		List<WebElement> actulalist=driver.findElements(By.xpath("//input[@class='react-date-picker__inputGroup__input']"));
		for(int i=0;i<actulalist.size();i++)
		{
			System.out.println(actulalist.get(i).getAttribute("value"));
			Assert.assertEquals(actulalist.get(i).getAttribute("value"), expectedlist[i]);
		}
		
		driver.close();
		
		
		
	}

}
