package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.HomePage;


public class HomePageTest extends BaseClass{
	 @Test(priority = 1)
	    public void verifyLanguageAlert() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.LanguageAlert();
	    }

	    @Test(priority = 2)
	    public void verifyTrainLiveVerification() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.TlVerification();
	    }

	    @Test(priority = 3)
	    public void verifyLogo() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyLogo();
	    }

	    @Test(priority = 4)
	    public void verifyUrl() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.UrlVerification();
	    }

	    @Test(priority = 5)
	    public void verifyWebsiteLaunchSuccess() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	      
	        rw.VerifyWebsitelaunchSuccess();
	    }

	    @Test(priority = 6)
	    public void verifyMainNavigationMenu() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyMainNavigationMenu();
	    }

	    @Test(priority = 7)
	    public void verifyFromStationFieldVisible() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyFromStationFieldVisible();
	    }

	    @Test(priority = 8)
	    public void verifyToStationFieldVisible() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyToStationFieldVisble();
	       
	    }

	    @Test(priority = 9)
	    public void verifyDateFieldVisible() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyDateFieldVisible();
	    }

	    @Test(priority = 10)
	    public void verifyBerthFieldOption() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyBerthFieldOption();
	    }

	    @Test(priority = 11)
	    public void verifyQuotaOption() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifyQuotaOption();
	    }

	    @Test(priority = 12)
	    public void verifySearchOption() throws InterruptedException {
	        HomePage rw = new HomePage(driver);
	        rw.VerifySearchOption();
	    }
   
    }

