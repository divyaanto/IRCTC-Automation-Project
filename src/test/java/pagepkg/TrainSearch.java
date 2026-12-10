package pagepkg;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class TrainSearch {
	WebDriver driver;
	 Actions act;
    WebDriverWait wait;
	 @FindBy(id="origin")
	 WebElement fromInput;
	 @FindBy(id="destination") 
	 WebElement toInput;
	 @FindBy(id="jDate")//input") 
	  WebElement dateInput;
	 @FindBy(xpath="//*[@id=\"journeyClass\"]/div") 
	  WebElement classInput;
	 @FindBy(xpath="//*[@id=\"journeyQuota\"]/div/div[3]/span") 
	  WebElement quotaInput;
	 @FindBy(xpath="//*[@id=\"ticketConcessionType\"]/div") 
	  WebElement concessionType;
	 @FindBy(xpath="//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/div/form/div[5]/div/span/label") 
	  WebElement flexibleDate;
	 @FindBy(xpath="//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/div/form/div[6]/div/button") 
	  WebElement searchBtn;
	 @FindBy(xpath = "//a[@aria-label='Menu Train']")
	 WebElement trainsMenu;

	 	@FindBy(xpath = "//a[@aria-label='Sub Menu of Train, Book ticket']")
	 	WebElement bookTicketOption;	    
	 	    public TrainSearch(WebDriver driver) {
	 	        this.driver = driver;
	 	        this.act=new Actions(driver);
	 	        PageFactory.initElements(driver, this);
	 	    }
		 
	 	   public void selectFromStation(String stationName) throws InterruptedException {
	 	    	
	 	    	fromInput.sendKeys(stationName);
	 	    	Thread.sleep(2000);
	 	    	fromInput.sendKeys(Keys.ARROW_DOWN,Keys.ENTER);
	 	    }
	 	   public void selectToStation(String stationName) throws InterruptedException {
	 		 
	 	    	toInput.sendKeys(stationName);
	 	    	Thread.sleep(2000);
	 	    	toInput.sendKeys(Keys.ARROW_DOWN,Keys.ENTER);
	 	    }
	 	   public void selectDate() throws InterruptedException {
	 		   dateInput.click();
	 		   Thread.sleep(1000);
	 		   //if you need next month
	 		   driver.findElement(By.xpath("//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/div/form/div[3]/div[1]/div/p-calendar/span/div/div/div[1]/a[2]/span")).click();
	 		   Thread.sleep(1000);
	 		   //select date 25
	 		   WebElement date= driver.findElement(By.xpath("//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/div/form/div[3]/div[1]/div/p-calendar/span/div/div/div[2]/table/tbody/tr[4]/td[6]/a"));
	 		   date.click();
	 	   }
	 	   public void selectClass() {
	 		   classInput.click();
	 		   WebElement classOption= driver.findElement(By.xpath("//*[@id=\"journeyClass\"]/div/div[4]/div/ul/p-dropdownitem[3]/li/span"));
	 		   act.moveToElement(classOption).click().perform();
	 	   }
	 	  public void selectQuota() {
	 		   quotaInput.click();
	 		   WebElement quotaOption= driver.findElement(By.xpath("//*[@id=\"journeyQuota\"]/div/div[4]/div/ul/p-dropdownitem[2]/li"));
	 		   act.moveToElement(quotaOption).click().perform();
	 	   }
	 	 public void selectConcession() {
	 		   concessionType.click();
	 		   WebElement conOption= driver.findElement(By.xpath("//*[@id=\"ticketConcessionType\"]/div/div[4]/div/ul/p-dropdownitem[3]/li/span"));
	 		   act.moveToElement(conOption).click().perform();
	 		   driver.findElement(By.xpath("//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/p-confirmdialog/div/div/div[3]/button[1]/span[2]")).click();
	 	   }
	 	public void selctFlexibleDate()
	 	{
	         flexibleDate.click();
	         }
	 	 public void searchButton() 
	 	 {
		         searchBtn.click();
		         }
	 	 public String ValidationMsgForEmptySearch() throws InterruptedException 
	 	 {
	 		  driver.navigate().back();
		 	    Thread.sleep(2000);
               fromInput.clear(); 
               toInput.clear();
               searchBtn.click();
               WebElement validatmsg=driver.findElement(By.xpath(""));
               return validatmsg.getText();
	 	 }
	 	
	 	
	 	 public void invalidDataSearch() throws InterruptedException, IOException {
	 	    fromInput.clear();
	 	    fromInput.sendKeys("INVALID123");
	 	    Thread.sleep(1000);

	 	    toInput.clear();
	 	    toInput.sendKeys("XYZ999");
	 	    Thread.sleep(1000);

	 	    searchBtn.click();
	 	    Thread.sleep(2000);
	 	    File s1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 		FileHandler.copy(s1, new File("./screenshot/Invaliddata.png"));
	 		System.out.println("BUG: From and To station accept invalid values with UI validation error");
	 	    String actualUrl = driver.getCurrentUrl();
            Assert.assertEquals( actualUrl,"https://www.irctc.co.in/nget/train-search","Bug: Invalid station data was accepted!,UI Validation Bug");
            System.out.println("Invalid data properly rejected");
	 	    
	 	    }
	 	public void screenshotVerify() throws IOException {
	 	    File screenshot = new File("./screenshot/Invaliddata.png");

	 	    Assert.assertTrue(
	 	        screenshot.exists(),
	 	        "Screenshot was not saved: " + screenshot.getAbsolutePath()
	 	    );
	 	}
	 	}
