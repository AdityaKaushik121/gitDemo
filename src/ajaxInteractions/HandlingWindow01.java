package ajaxInteractions;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import static org.openqa.selenium.support.locators.RelativeLocator.*;
import org.openqa.selenium.io.FileHandler;

public class HandlingWindow01 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://rahulshettyacademy.com/loginpagePractise/#");

String parent=driver.getWindowHandle();
System.out.println("Parent Window Id: "+parent);

WebElement name=driver.findElement(By.xpath("//a[contains(text(),'Free Access to InterviewQues')]"));
name.click();
//File file=name.getScreenshotAs(OutputType.FILE);


//FileUtils.copyFile(file, new File("logo.png"));
System.out.println(name.getRect().getDimension().getHeight());

System.out.println(name.getRect().getDimension().getWidth());
//driver.findElement(with(By.tagName("input")).below(ele)).click();
//driver.findElement(with(By.xpath(""))).
String filePath="C:\\Users\\Kaush\\Desktop\\myscr.jpg";
File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
FileHandler.copy(screenshotFile, new File(filePath));
System.out.println("Screenshot saved to: " + filePath);

Set<String> allWins=driver.getWindowHandles();

Iterator<String> itr=allWins.iterator();

String parentID= itr.next();
String childID=itr.next();
System.out.println("ParentID: "+parentID);
System.out.println("ChildID: "+childID);

	}

}
