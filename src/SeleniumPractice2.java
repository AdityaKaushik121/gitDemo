import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumPractice2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));	
		Thread.sleep(5000);
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(100));
		
		String ele="//input[@id='alertbtn']";
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(ele)));
		driver.findElement(By.xpath(ele)).click();
		String alertMessage = driver.switchTo().alert().getText();
		System.out.println("Alsert Message is: " + alertMessage);
		driver.switchTo().alert().accept();

		String[] message = alertMessage.split(" ");

	}

}
