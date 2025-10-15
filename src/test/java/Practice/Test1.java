package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test1 {
	 public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://fleekitsolutions.com/");
		driver.findElement(By.linkText("BLOGS")).click();
		WebElement btn = driver.findElement(By.cssSelector("a[class=\'next page-numbers\']"));
//		 FluentWait<WebElement> wait=new FluentWait<WebElement>(driver);
		 
		 
	}}

