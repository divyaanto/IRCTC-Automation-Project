package reportpkg;

import java.io.IOException;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.BookingPage;
import pagepkg.HomePage;
import pagepkg.LoginPage;
import pagepkg.TrainSearch;
import utilpkg.ExcelUtils;


public class IRCTCE2ETestExtentReport {
	WebDriver driver;
	 
    ExtentSparkReporter reporter;
    ExtentTest test;
    ExtentReports extent;

    String baseUrl = "https://www.irctc.co.in/nget/train-search";
    @BeforeTest
    public void extentReport() {
        reporter = new ExtentSparkReporter("./Reports/IRCTCreport1.html");
        reporter.config().setDocumentTitle("IRCTC E2E Automation Report");
        reporter.config().setReportName("E2E test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("host name", "local host");
        extent.setSystemInfo("os", "windows11");
        extent.setSystemInfo("tester name", "Divya Tressa Anto");
        extent.setSystemInfo("browser name", "chrome");

        driver = new ChromeDriver();
        driver.get(baseUrl);
    }

    @BeforeMethod
    public void befmtd() {
    	test=extent.createTest("IRCTC E2E Automation Test");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }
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
    @Test(priority=13)
	 public void verifySelectFromStation() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectFromStation("KTYM");
	 }

	 @Test(priority=14)
	 public void verifySelectToStation() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectToStation("kollam");
	 }

	 @Test(priority=15)
	 public void verifySelectDate() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectDate();
	 }

	 @Test(priority=16)
	 public void verifySelectClass() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectClass();
	 }

	 @Test(priority=17)
	 public void verifySelectQuota() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectQuota();
	 }

	 @Test(priority=18)
	 public void verifySelectConcession() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectConcession();
	 }

	 @Test(priority=19)
	 public void verifySelectFlexibleDate() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selctFlexibleDate();
	 }

	 @Test(priority=20)
	 public void verifySearchButton() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.searchButton();
	 }
	
	 @Test(priority = 21)
	 public void verifyTrainResultsDisplayed() {
	     BookingPage sr = new BookingPage(driver);
	     sr.verifyTrainResultsDisplayed();
	 }

	 @Test(priority = 22)
	 public void printTrainResults() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printTrainResults();
	 }

	 @Test(priority = 23)
	 public void printTrainHeadings() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printTrainHeadings();
	 }

	 @Test(priority = 24)
	 public void printDepartureAndArrivalDetails() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printDepartureAndArrivalDetails();
	 }

	 @Test(priority = 25)
	 public void printClassAndAvailabilityDetails() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printClassAndAvailabilityDetails();
	 }

	 @Test(priority = 26)
	 public void printFares() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printFares();
	 }

	 @Test(priority = 27)
	 public void printTrainCount() {
	     BookingPage sr = new BookingPage(driver);
	     System.out.println("\nNumber of train results: " + sr.getTrainCount());
	 }

	 @Test(priority = 28)
	 public void clickRefresh() {
	     BookingPage sr = new BookingPage(driver);
	     sr.clickRefresh(0);
	   
	 }

	 @Test(priority = 29)
	 public void clickModifySearch() {
	     BookingPage sr = new BookingPage(driver);
	     sr.clickModifySearch();}
	
	 @Test(priority=30)
	 public void verifyInvalidDataSearch() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     Thread.sleep(3000);
	        driver.navigate().back();
		 	   Thread.sleep(1000);
	     rw1.invalidDataSearch();
	 }
	 @Test(priority = 31)
	 public void verifyScreenshotSaved() throws IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.screenshotVerify();
	 }     	        
	    
	 @DataProvider(name = "loginData")
	    public Object[][] getData() throws IOException {
	        String path = "C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\DataDrivenPgm\\irctc.xlsx";
	        return ExcelUtils.getTestData(path, "Sheet1");}
	

	    @Test(priority = 32)
	    public void verifyLoginNavigationButton() {
	        LoginPage rw = new LoginPage(driver);
	        rw.LoginNavigation();
	    }

	    @Test(priority = 33)
	    public void verifyUsernameField() {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifyUsernameField();
	    }

	    @Test(priority = 34)
	    public void verifyPasswordField() {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifypasswordField();
	    }

	    @Test(priority = 35)
	    public void verifySignInButton() {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifySignInBtn();
	    }

	    @Test(priority = 36, dataProvider = "loginData")
	    public void loginWithDataProvider(String username, String password) throws InterruptedException {
	        LoginPage rw = new LoginPage(driver);
	        rw.VerifyinvalidTestdata(username, password);
	    }

	    @Test(priority = 37)
	    public void enterUsernameAndPassword() {
	        LoginPage rw = new LoginPage(driver);
	        rw.setValues("DivyaTressa", "Ab@12divya34");
	    }

	    @Test(priority = 38)
	    public void signIn() {
	        LoginPage rw = new LoginPage(driver);
	        rw.SignIn();
	    }
	
    @AfterTest
    public void tearDown() {
        extent.flush();
    }

@AfterMethod
public void browserClose(ITestResult result) throws IOException {
if (result.getStatus() == ITestResult.FAILURE) {
    test.log(Status.FAIL, "test case failed is " + result.getName());
    test.log(Status.FAIL, "test case failed is " + result.getThrowable());
} else if (result.getStatus() == ITestResult.SKIP) {
    test.log(Status.SKIP, "test case skipped is " + result.getName());
} else if (result.getStatus() == ITestResult.SUCCESS) {
    test.log(Status.PASS, "test case passed is " + result.getName());
}
}
}


