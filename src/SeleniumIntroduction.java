import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SeleniumIntroduction {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Thread.sleep(5000);
		String ActualText=driver.findElement(By.xpath("//a[@class='selected']//span[text()='Flights']")).getText();
		System.out.println("ActualText is: "+ActualText);
		Assert.assertEquals(ActualText, "Flights");
		driver.get("https://www.google.com");
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);
		driver.quit();
	}

}
