package traversing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Traversing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//folloing-sibling traverse
		String textbutton=driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button")).getText();
		System.out.println(textbutton);
		
		//patent-parent traverse
		String text=driver.findElement(By.xpath("//header/div/button[1]/parent::div/parent::header")).getText();
		System.out.println(text);
		
		driver.close();
		
		
		
		
		

	}

}
