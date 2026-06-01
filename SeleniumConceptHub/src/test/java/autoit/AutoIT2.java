package autoit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoIT2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String downloadpath=System.getProperty("user.dir");
		WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();

		prefs.put("download.default_directory", downloadpath);
		prefs.put("download.prompt_for_download", false);
		prefs.put("download.directory_upgrade", true);
		prefs.put("safebrowsing.enabled", true);

		options.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		//driver.get("https://the-internet.herokuapp.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//a[@id='pickfiles']")).click();
		Runtime.getRuntime().exec("C:\\Users\\ABHISHEK\\OneDrive\\Documents\\AutoITTest\\fileupload.exe");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='processTask']")));
		driver.findElement(By.xpath("//button[@id='processTask']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='pickfiles']")));
		driver.findElement(By.xpath("//a[@id='pickfiles']")).click();
		//a[@id='pickfiles']
		File f=new File(downloadpath+"/Abhishek_Galinde_Senior_QA_Resume_1June2026.pdf");
		if(f.exists())
		{
			System.out.println("file found");
			Assert.assertTrue(f.exists());
			if(f.delete())
			{
				System.out.println("file deleted");
			}
		}
		driver.close();

	}

}
