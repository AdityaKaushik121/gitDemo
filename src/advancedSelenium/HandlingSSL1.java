package advancedSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingSSL1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	ChromeOptions opt=new ChromeOptions();	
	opt.setAcceptInsecureCerts(true);
	WebDriver driver=new ChromeDriver(opt);
	driver.get("https://expired.badssl.com/");
	}

}
