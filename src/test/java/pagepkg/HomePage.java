package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage {
	 WebDriver driver;

	 @FindBy(xpath="/html/body/app-root/app-home/div[1]/app-header/div[2]/div[3]/img")
	 WebElement logo;
	 @FindBy(xpath="/html/body/app-root/app-home/div[1]/app-header/p-dialog[2]/div/div/div[2]/div/form/div[2]/button[2]") 
	 WebElement english;
	 @FindBy(xpath="//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/div/div[2]/label")
	 WebElement bookTicketText;
	 @FindBy(xpath="/html/body/app-root/app-home/div[1]/app-header/div[2]/div[2]/div[2]/nav/ul/li[3]/a/span/strong")
	 WebElement Trains;
	 @FindBy(id="origin")
	 WebElement fromInput;
	 @FindBy(id="destination") 
	 WebElement toInput;
     @FindBy(id="jDate")//input") 
	 WebElement dateInput;
	 @FindBy(xpath="//*[@id=\"journeyClass\"]/div") 
	 WebElement classInput;
     @FindBy(xpath="//*[@id=\"journeyQuota\"]/div/div[3]/span") 
	 WebElement quotaBtn;
	 @FindBy(xpath="//*[@id=\"divMain\"]/div/app-main-page/div/div/div[3]/div[1]/div/app-jp-input/div/form/div[6]/div/button") 
	 WebElement searchBtn;    
	 	    public HomePage(WebDriver driver) {
	 	        this.driver = driver;
	 	        PageFactory.initElements(driver, this);
	 	    }
	 	    public void LanguageAlert() {
	 	    	english.click();
	 	    }
	 	    public void TlVerification() throws InterruptedException {
	 	        String expTtl = "IRCTC – Official Indian Railway Catering & Tourism Corporation Portal";
	 	        String actTtl = driver.getTitle();
	 	        System.out.println("exp:"+expTtl);
	 	        System.out.println("act:"+actTtl);
	 	        Assert.assertEquals(expTtl, actTtl);
	 	        System.out.println("Title Verified");
	 	    }
	 	    public void VerifyLogo() {
	 	    	boolean logostatus = logo.isDisplayed();
	 	    	Assert.assertTrue(logostatus);
	 	    	System.out.println("logo is present" + logostatus);
	 	    }
	 	   public void UrlVerification() {
	 		   String expURL="https://www.irctc.co.in/nget/train-search";
	 		   String actURL = driver.getCurrentUrl();
	 		  Assert.assertEquals(expURL, actURL);
	 	        System.out.println("URL Verified");
	 	   }
	 	   public void VerifyWebsitelaunchSuccess() {
	 		  Assert.assertTrue(bookTicketText.isDisplayed(),"website launch failed");
	 		  System.out.println("Website launched Successfully");
	 		  }
	 	  public void VerifyMainNavigationMenu() { 
	 		  Assert.assertTrue((Trains).isDisplayed(),
	                "Search option is not displayed");
	 	  }
	 	 public void VerifyFromStationFieldVisible() { 
	 		 Assert.assertTrue((fromInput).isDisplayed(),
	                "Search option is not displayed");
	 	 }
	 	public void VerifyToStationFieldVisble() { 
	 		Assert.assertTrue((toInput).isDisplayed(),
                "Search option is not displayed");
	 		}
	 	public void VerifyDateFieldVisible() { 
	 		Assert.assertTrue((dateInput).isDisplayed(),
                "Search option is not displayed");
	 		}
	 	public void VerifyBerthFieldOption() { 
	 		Assert.assertTrue((classInput).isDisplayed(),
                "Search option is not displayed");
	 		}
	 	public void VerifyQuotaOption() {
	 		Assert.assertTrue((quotaBtn).isDisplayed(),
	            "Quota option is not displayed");
	 		}
	 	public void VerifySearchOption() { 
	 		Assert.assertTrue((searchBtn).isDisplayed(),
                "Search option is not displayed");
	 		}
    }
	 	   
	 	    
	 	    

