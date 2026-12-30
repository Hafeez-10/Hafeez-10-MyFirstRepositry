package Task;
import java.util.*;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Utility.ExcelUtility;
import Utility.PropertiesUtility;

public class PraticeTask {
	@Test
	public void Task() throws Exception {
		
		PropertiesUtility pu=new PropertiesUtility();
		ExcelUtility eu=new ExcelUtility();
		
		String browser=pu.getProperties("browser");
		String url=pu.getProperties("url");
		String name=eu.getDataFromExcel("Sheet1", 1, 0);
		String role=eu.getDataFromExcel("Sheet1", 1, 1);
		String email=eu.getDataFromExcel("Sheet1", 1, 2);
		String location=eu.getDataFromExcel("Sheet1", 1, 3);
		String department=eu.getDataFromExcel("Sheet1", 1, 4);
		
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		String parentWindow=driver.getWindowHandle();
		
		Thread.sleep(5000);
		
		driver.findElement(By.id("button1")).click();
		
		Set<String> windows=driver.getWindowHandles();
		
		for (String string : windows) {
			if (string!=parentWindow) {
				driver.switchTo().window(string);
				driver.manage().window().maximize();
			}
		}
		
		driver.findElement(By.id("nameInput")).sendKeys(name);
		driver.findElement(By.id("roleInput")).sendKeys(role);
		driver.findElement(By.id("emailInput")).sendKeys(email);
		driver.findElement(By.id("locationInput")).sendKeys(location);
		driver.findElement(By.id("departmentInput")).sendKeys(department);
		
		driver.findElement(By.id("addBtn")).click();
		

		//  //tbody//td[contains(text(),'Vinoth R')]
		
		
		String actname=driver.findElement(By.xpath("//tbody//td[contains(text(),'"+name+"')]")).getText();
		
		if (actname.equals(name)) {
			System.out.println("======= Name Is Verified =======");
		} else {
			System.out.println("======= Name Is Not Verified =======");
		}
		
		
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='myTable']/tbody/tr"));

		WebElement lastRow = rows.get(rows.size() - 1);
		System.out.println(lastRow.getText());
		
	}

}
