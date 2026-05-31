package windowswitch;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowsSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize(); 
		driver.findElement(By.xpath("//a[contains(@href,'documents')]")).click();
		Set<String> windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		String parentWindow=it.next();
		String ChildWindow=it.next();
		
		driver.switchTo().window(ChildWindow);
		
		System.out.println(driver.findElement(By.xpath("//p[@class='im-para red']")).getText());
		String text=driver.findElement(By.xpath("//p[@class='im-para red']")).getText();
		//String emailid =text.split("@")[1].split(" ")[0];
		String emailid	=driver.findElement(By.xpath("//p[@class='im-para red']")).getText().split("@")[1].split(" ")[0];
		System.out.println(emailid);
		driver.switchTo().window(parentWindow);
		driver.findElement(By.id("username")).sendKeys(emailid);
		driver.close();
		
		//Please email us at mentor@rahulshettyacademy.com with below template to receive response
		//1: Please email us at mentor
		//2: rahulshettyacademy.com with below template to receive response
		//1:  rahulshettyacademy.com
		//2:  with below template to receive response
		
		
	}

}
