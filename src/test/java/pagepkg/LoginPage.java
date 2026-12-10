package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
	 WebDriver driver;
	 WebDriverWait wait;
	 @FindBy(xpath="/html/body/app-root/app-home/div[1]/app-header/p-dialog[2]/div/div/div[2]/div/form/div[2]/button[2]") 
	    WebElement english;
	 @FindBy(xpath = "/html/body/app-root/app-home/div[1]/app-header/div[2]/div[2]/div[2]/nav/ul/li[2]/a")
	    WebElement Login;
	 @FindBy(xpath = "//input[@formcontrolname='userid']")
	    WebElement UserName;
     @FindBy(xpath = "//input[@formcontrolname='password']")
	    WebElement passwd;
     @FindBy(xpath = "//button[normalize-space()='SIGN IN']")
	    WebElement SignInBtn;
     @FindBy(xpath="/html/body/app-root/app-home/div[2]/app-login/p-dialog[1]/div/div/div[2]/div[2]/div/div/div/div[2]/form/div[1]")WebElement errorMessage;
	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    public void LanguageAlert() {
 	    	english.click();
 	    }
	    
       public void LoginNavigation() {
	         Login.click();
	    }
       public void VerifyUsernameField() {
       wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       wait.until(ExpectedConditions.visibilityOf(UserName));
       boolean status=UserName.isDisplayed();
       Assert.assertTrue(status);
       System.out.println(status);
       System.out.println("Username field is displayed");
       }
       
       public void VerifypasswordField() {
    	   boolean status=passwd.isDisplayed();
       Assert.assertTrue(status);
       System.out.println("Password field is displayed"+ status);
       }
       public void VerifySignInBtn() {
       boolean status=SignInBtn.isDisplayed();
       Assert.assertTrue(status);
       System.out.println("SignIn Button is displayed");
       }
       

        public void setValues(String name, String password) {
        	UserName.clear();
        	UserName.sendKeys(name);
	        passwd.clear();
	        passwd.sendKeys(password);
	    }
	   public void SignIn() {
	        
	       SignInBtn.click();
	       System.out.println(driver.getCurrentUrl());
	    }
	   
		   
	   public void VerifyinvalidTestdata(String name,String password) {
		   UserName.clear();
		   UserName.sendKeys(name);
		   passwd.clear();
	        passwd.sendKeys(password);
	        Assert.assertTrue(UserName.isDisplayed());
			System.out.println("Invalid datatest passed for:" + name);
		   }
	   }   

