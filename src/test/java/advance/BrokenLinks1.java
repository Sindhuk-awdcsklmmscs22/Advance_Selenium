package advance;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks1 {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
		List<WebElement> blinks = driver.findElements(By.xpath("//a"));
		
		for (int i = 0; i < blinks.size(); i++) {
			for(WebElement link : blinks) {
				String url = link.getAttribute("href");
				if (url==null || url.isEmpty()) {
					System.out.println("we cant check");
					continue;
				}
				try {
	                URL u = new URL(url);
	                HttpURLConnection connection = (HttpURLConnection) u.openConnection();
	                
	                connection.connect();
	                
	                if (connection.getResponseCode() >= 400) {
	                    System.out.println(url + " is a broken link. Code: " + connection.getResponseCode());
	                } else {
	                    System.out.println(url + " is valid.");
	                }
	            } catch (Exception e) {
	            }
			}
		}
		
		driver.quit();
	}
}
