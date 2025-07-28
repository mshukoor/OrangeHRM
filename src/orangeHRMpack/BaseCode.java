package orangeHRMpack;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BaseCode {
	public static WebDriver driver;
	
	@BeforeTest
	public void launchBrowser() throws IOException {
		
		System.setProperty("webdriver.chrome.driver","D:\\Selenium Setup files\\Drivers\\Chrome\\chromedriver-win64\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("http://localhost/orangehrm/orangehrm-5.7/orangehrm-5.7/web/index.php/dashboard/index");
		driver.manage().window().maximize();	
		
	}
	
	@Test(priority=1)
    public void login() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
            .sendKeys("mshukoor");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")))
            .sendKeys("Shukoor@123");
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[text()=' Login ']"))).click();
        
        // Verify login was successful
        wait.until(ExpectedConditions.urlContains("dashboard"));
    }

    @Test(priority=2, dependsOnMethods = "login")
    public void titleVerification() {
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "OrangeHRM", "Title verification failed");
    }
	
	@AfterTest
	public void tearDown() {
		if(driver !=null) {
			driver.quit();
		}
	}

}
