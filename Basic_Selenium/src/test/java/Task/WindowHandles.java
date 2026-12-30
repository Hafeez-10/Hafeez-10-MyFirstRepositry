package Task;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		
		String parentWindow=driver.getWindowHandle();
		
		driver.findElement(By.xpath("//h2[contains(text(),'Watches')]/following::button[1]")).click();
		
		Set<String> allwindowhandles=driver.getWindowHandles();
		
		
		for (String window : allwindowhandles) {
			
			if (!window.equals(parentWindow)) {
				
				driver.switchTo().window(window);
			}
		}
		
		
		
		
		//  //button[contains(text(),'Add to Cart')]
		
	}
}
