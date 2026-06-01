package Tasks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FutureDate {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.makemytrip.com/flights/?cmp=SEM|D|DF|B|Brand|Brand-BrandExact_DT|B_M_Makemytrip_Search_Exact|RSA|&ef_id=:G:s&msclkid=059a9b275e1015b98627f1337e1387a9");
		Thread.sleep(3000);
		WebElement departure = driver.findElement(By.xpath("//span[text()='Departure']"));
		departure.click();
		
		while(true){
			List<WebElement> targetDate = driver.findElements(By.xpath("//div[@aria-disabled='false' and contains(@aria-label,'Jul 28')]"));
			if (!targetDate.isEmpty()) {
				targetDate.get(0).click();
				break;
			} else {
				WebElement next = driver.findElement(By.xpath("//span[@aria-label='Next Month']"));
				next.click();
				Thread.sleep(1000);
			}
		}
	}

}
