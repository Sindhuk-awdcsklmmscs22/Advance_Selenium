package Tasks;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class RedBus {

	@Test
	public void redBusList() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter FROM : ");
		String src = sc.next();
		
		System.out.println("Enter TO : ");
		String dest = sc.next();
		
		System.out.println("Enter DATE : ");
		String date = sc.next();
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.redbus.in/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//input[@id='srcinput']")).sendKeys(src);
		
		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(@aria-label,'"+src+"')]"))).click();
		
//		List<WebElement> fromlistSuggestions = driver.findElements(By.xpath("//div[@class='leftContent___d79422']//div[contains(@aria-label,'"+src+"')]"));
//		for (WebElement from : fromlistSuggestions) {
//			String value = from.getText();
//			//System.out.println(value);
//			if (value.contains("MVP Colony")) {
//				wait.until(ExpectedConditions.elementToBeClickable(from)).click();
//				//from.click();
//				break;
//			}
//		}
		
		driver.findElement(By.xpath("//input[@id='destinput']")).sendKeys(dest);

		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//div[contains(@aria-label,'"+dest+"')]"))).click();
		
//		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//		        By.xpath("//div[contains(@aria-label,'Chennai')]")));
//		List<WebElement> tolistSuggestions = driver.findElements(By.xpath("//div[@class='leftContent___d79422']//div[contains(@aria-label,'Chennai')]"));
//		for (WebElement to : tolistSuggestions) {
//			String value1 = to.getText();
//			//System.out.println(value);
//			
//			if (value1.contains("Alandur")) {
//		        wait.until(ExpectedConditions.elementToBeClickable(to)).click();
//		        break;
//		    }
//		}
		
		driver.findElement(By.xpath("//div[contains(@aria-label,'Select Date of Journey')]")).click();
		driver.findElement(By.xpath("//span[contains(text(),'"+date+"')]")).click();
		
		driver.findElement(By.xpath("//button[@aria-label='Search buses']")).click();
		
		List<WebElement> travelAndDroptime = driver.findElements(By.xpath("//div[@class='travelsName___023aae'] | //p[@class='droppingTime___4f479a']"));
		for (WebElement result : travelAndDroptime) {
			
			System.out.print(result.getText());
			System.out.println();
		}
		
		driver.quit();
	}
}
