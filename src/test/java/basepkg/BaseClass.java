package basepkg;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;





public class BaseClass {
	 public static WebDriver driver;
public static Actions act;
	    @BeforeClass
	    public void setUp() {
	        driver = new ChromeDriver();
	        act=new Actions(driver);
	        driver.get("https://www.irctc.co.in/nget/train-search");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        driver.manage().window().maximize();
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    }
	    
}

