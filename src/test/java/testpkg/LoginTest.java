package testpkg;



import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPage;

import utilpkg.ExcelUtils;


public class LoginTest extends BaseClass{
	 @DataProvider(name = "loginData")
	    public Object[][] getData() throws IOException {
	        String path = "C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\DataDrivenPgm\\irctc.xlsx";
	        return ExcelUtils.getTestData(path, "Sheet1");}
	 @Test(priority = 1)
	    public void verifyLanguageAlert() {
	        LoginPage rw = new LoginPage(driver);
	        rw.LanguageAlert();
	    }

	    @Test(priority = 2)
	    public void verifyLoginNavigationButton() {
	        LoginPage rw = new LoginPage(driver);
	        rw.LoginNavigation();
	    }

	    @Test(priority = 3)
	    public void verifyUsernameField() {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifyUsernameField();
	    }

	    @Test(priority = 4)
	    public void verifyPasswordField() {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifypasswordField();
	    }

	    @Test(priority = 5)
	    public void verifySignInButton() {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifySignInBtn();
	    }

	    @Test(priority = 6, dataProvider = "loginData")
	    public void loginWithDataProvider(String username, String password) throws InterruptedException {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifyinvalidTestdata(username, password);
	    }

	    @Test(priority = 7)
	    public void enterUsernameAndPassword() {
	        LoginPage rw = new LoginPage(driver);
	        rw.setValues("DivyaTressa", "Ab@12divya34");
	    }

	    @Test(priority = 8)
	    public void signIn() {
	        LoginPage rw = new LoginPage(driver);
	        rw.SignIn();
	    }
	
			}
				
				
	    
	


