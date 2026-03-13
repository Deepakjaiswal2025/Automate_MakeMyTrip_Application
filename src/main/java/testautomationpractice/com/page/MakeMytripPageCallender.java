package testautomationpractice.com.page;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class MakeMytripPageCallender {
	static WebDriver driver;
	public static void main(String[] agrs) throws InterruptedException {
	    driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.makemytrip.com/");
//		
//		Thread.sleep(3000);
//		//WebElement departure = driver.findElement(By.xpath("//label[@for='departure']"));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement departure = wait.until(
//		    ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//label[@for='departure']")
//		    )
//		);
//		departure.click();	
//		//departure.click();
		Thread.sleep(3000);
		
		//close the login popup 
		WebElement loginPopup = driver.findElement(By.xpath("//span[@class='commonModal__close']"));
		loginPopup.click();
		selectDate("April","2026","5");
		
		
		
	}
	public static void selectDate(String targetMonth, String targetYear, String targetDate) {
		// click departure for calender.
		WebElement departure = driver.findElement(By.xpath("//label[@for='departure']"));
		departure.click();
		
		 // Loop will run until required month-year appears
	    while (true) {
	        // Get current visible month-year text (Example: "March 2026")
	        String currentText  = driver.findElement(By.xpath("(//div[contains(@class, 'DayPicker-Caption')])[1]")).getText();
	        
	       
	        // split into month and year
	        
	        String currentMonth = currentText.split(" ")[0];
	        String currentYear = currentText.split(" ")[1];
	        
	        if(currentMonth.equals(targetMonth) && currentYear.equals(targetYear)) {
	        	    break;
	        }
	        
	        // Convert year into integer for comparison
	        int currentYearInt = Integer.parseInt(currentYear);
	        
	        int targetYearInt = Integer.parseInt(targetYear);
	        
	        // campare first year
	        if(currentYearInt<targetYearInt) {
	        	      // click next button
	        	 driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
	        	 
	        }
	        else if(currentYearInt>targetYearInt) {
	        	 // click previous button
	        	 driver.findElement(By.xpath("//span[@aria-label='Previous Month']")).click();
	        	 
           }else {
               // Same year decide by month
               if (currentMonth.equals(targetMonth)) {
                   break;
               } else {
                   driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
               }
           }
	        
	        
	    
	    
	    }
	    // Once correct month appears → click the required date
	    driver.findElement(
	            By.xpath("//p[text()='" + targetDate + "']")
	    ).click();
		
		
	}

}
