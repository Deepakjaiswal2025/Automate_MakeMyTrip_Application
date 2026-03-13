package testautomationpractice.com.utilites;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSVUtiles {
	// general approach to get data from CSV file
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		
		String path = "C:\\subline\\detail.csv";
		
		FileReader file = new FileReader(path);
		BufferedReader br = new BufferedReader(file);
		
		String line;
		br.readLine(); // for skiped header;
		
		while ((line = br.readLine()) != null) {

		    String[] data = line.split(",");

		    //System.out.println("Username: " + data[0]);
		    //System.out.println("Password: " + data[1]);
		    String username = data[0];
		    String password = data[1];
		    driver.findElement(By.name("username")).clear();
		    driver.findElement(By.name("username")).sendKeys(username);
		    driver.findElement(By.name("password")).clear();
		    driver.findElement(By.name("password")).sendKeys(password);
		    
		    driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		    driver.navigate().back();
		}
		br.close();
		driver.quit();

	}
	
	
	
	

}
