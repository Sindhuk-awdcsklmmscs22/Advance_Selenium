package advance;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/table?scenario=1");

		//--------------//td[position() mod 2=1]---->odd cell data

		List<WebElement> table = driver.findElements(By.xpath("//td[position() mod 2=0]"));
//		for (int i = 0; i < table.size(); i++) {
//			String row = table.get(i).getText();
//			System.out.println(row);
//		}

//		for (WebElement row : table) {
//		    String rowText = row.getText();
//		    System.out.println(rowText);
//		}

		Iterator<WebElement> itr = table.iterator();

		while (itr.hasNext()) {
			String rowText = itr.next().getText();
			System.out.println(rowText);
		}
		driver.quit();
	}

}
