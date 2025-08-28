package orangeHRMpack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import javax.swing.event.MenuKeyEvent;
import javax.tools.Tool;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PIM extends BaseCode {
    WebDriverWait wait;

    @Test(dependsOnMethods = "login")
    public void testPIMFunctionality() throws AWTException {
        wait = new WebDriverWait(driver, 10);

        // Clicking on the PIM menu
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();

        // Verifying the page title
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "OrangeHRM", "PIM page title verification failed");

        //Clicking on the Add button
        WebElement AddButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Add ']")));
        AddButton.click();
        
        //Enter First Name
        WebElement FirstName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        FirstName.sendKeys("Muhammed");
        
        //enter middle name
        WebElement MiddleName= wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName")));
        MiddleName.sendKeys("Shukoor");
        
        //Enter last Name
        WebElement LastName=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName")));
        LastName.sendKeys("M");
        
        //Entering Employee ID
        WebElement EmployeeId=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Employee Id']//following::input[1]")));
        EmployeeId.getAttribute("value");
        
        //clicking on the ToggleButton
        WebElement CreateLoginDetail=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Create Login Details']//following::span[1]")));
        CreateLoginDetail.click();
        
        //Clicking on the Plus button
        WebElement imageAddBtn= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[1]/div/div[2]/div/button/i")));
        imageAddBtn.click();
        
	        Robot robot = new Robot();

        StringSelection select= new StringSelection("C:\\Users\\mshuk\\OneDrive\\Pictures\\image.jpg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select, null);
        
        robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
        robot.keyPress(java.awt.event.KeyEvent.VK_V);
        
        robot.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);
        robot.keyRelease(java.awt.event.KeyEvent.VK_V);
         
        robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
        robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
        
//        String imagePath="C:\\Users\\mshuk\\OneDrive\\Pictures\\image.jpg";
//        uploadfile(imagePath);
//        
        //Enter the username
        WebElement username=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Username']//following::input[1] ")));
        username.sendKeys("mshukoorm");
        
        //Enter password
        WebElement password=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Password']//following::input[1] ")));
        password.sendKeys("12345abcd");
        
        //Enter confirm password
        WebElement confirmPassword=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Confirm Password']//following::input[1] ")));
        confirmPassword.sendKeys("12345abcd");
        
        
        
        //Clicking on the save button
        WebElement Save= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Save ']")));
        Save.click();
        
        
        
    }

//	private void uploadfile(String imagePath) throws AWTException {
//		StringSelection select= new StringSelection(imagePath);
//		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(select,null);
//		
//		Robot robot = new Robot();
//		
//		robot.keyPress(KeyEvent.VK_CONTROL);
//		robot.keyPress(KeyEvent.VK_V);
//		
//		robot.keyRelease(KeyEvent.VK_CONTROL);
//		robot.keyRelease(KeyEvent.VK_V);
//		
//		robot.keyPress(KeyEvent.VK_ENTER);
//		robot.keyRelease(KeyEvent.VK_ENTER);
//				
//	}
}
