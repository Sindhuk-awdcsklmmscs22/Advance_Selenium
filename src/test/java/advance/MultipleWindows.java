package advance;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindows {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleTabs?sublist=3");
		String parent = driver.getWindowHandle();
		
		driver.findElement(By.tagName("button")).click();
		
		Set<String> childWindows = driver.getWindowHandles();
		childWindows.remove(parent);
		for(String windows : childWindows) {
			driver.switchTo().window(windows);
		}

	}
}
