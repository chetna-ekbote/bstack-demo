package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverfactory {
	public static WebDriver SetUp() {
		return new ChromeDriver();


	}
}
