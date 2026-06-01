package Tasks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WebTable {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement scrollPoint = driver.findElement(By.xpath("//h2[contains(text(),'Pagination Web Table')]"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", scrollPoint);
		
		List<WebElement> pagination = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
		
		for(int i=0; i<pagination.size(); i++) {
			pagination = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
			WebElement pagelink = pagination.get(i);
			pagelink.click();
			Thread.sleep(3000);
			 List<WebElement> headset = driver.findElements(By.xpath("//td[contains(text(),'VR Headset')]"));
			if (headset.size()>0) {
				WebElement checkbox = driver.findElement(By.xpath("//td[contains(text(),'VR Headset')]/following-sibling::td/input"));
				WebElement price = driver.findElement(By.xpath("//td[contains(text(),'VR Headset')]/following-sibling::td[contains(text(),'$')]"));
				checkbox.click();
				System.out.println(price.getText());
			}
		}
	}

}
