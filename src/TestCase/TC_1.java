package TestCase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("URl"); //Enter the URL of the Page
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement slot_10 = driver.findElement(By.id("slot-10"));
		slot_10.click();
		driver.findElement(By.id("reserve")).click();   //Message should be displayed as slot unavailable
		
		
	}
}
