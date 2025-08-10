package Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitMechanism {
	  public static WebElement waitForVisibility(WebDriver driver, By locator, int timeInSeconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    public static WebElement waitForClickability(WebDriver driver, By locator, int timeInSeconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    public static boolean waitForUrlContains(WebDriver driver, String partialUrl, int timeInSeconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	        return wait.until(ExpectedConditions.urlContains(partialUrl));
	    }
	    
	    public static void sleep() {
			try{
				Thread.sleep(3000);
			}catch(Exception e) {
				e.getMessage();
			}
		}
}
