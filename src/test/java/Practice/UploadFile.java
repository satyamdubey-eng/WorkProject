package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tus.io/demo");
		WebElement uploadButton = driver.findElement(By.xpath("//input[@id='P0-0']"));
//		uploadButton.click();
//		String file = "C:\\Users\\Fleek IT\\Downloads\\download.jpg";
		uploadButton.sendKeys("C:\\Users\\Fleek IT\\Downloads\\download.jpg");
	}

}
