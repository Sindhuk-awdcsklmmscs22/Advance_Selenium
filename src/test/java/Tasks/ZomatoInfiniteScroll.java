package Tasks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ZomatoInfiniteScroll {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.zomato.com/hyderabad/restaurants");
		WebElement endPoint = driver.findElement(By.xpath("//p[contains(text(),'Explore options near me')]"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		int previousCount = 0;
        while (true) {
            js.executeScript("arguments[0].scrollIntoView(false);", endPoint);
            Thread.sleep(2000);
            List<WebElement> restaurants = driver.findElements(By.tagName("h4"));
            int currentCount = restaurants.size();
            for (WebElement r : restaurants) {
                System.out.println(r.getText());
            }
            if (currentCount == previousCount) {
                System.out.println("No more restaurants to load.");
                break;
            }
            previousCount = currentCount;
        }
	}

}
