package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://fleekitsolutions.com/");
		driver.findElement(By.linkText("BLOGS")).click();
		int count =1;
		for(int i =1 ; i<18; i++) {
			driver.findElement(By.cssSelector("a[class=\'next page-numbers\']")).click();
			count++;
		}
		System.out.println("Total number of blogs are :" + count);
	}

}
