package testpkg;

import java.io.IOException;


import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPage;
import pagepkg.TrainSearch;

public class TrainSearchTest extends BaseClass {
	 @Test(priority=1)
	    public void testLogin() throws InterruptedException, IOException {
	        LoginPage rw = new LoginPage(driver);
	        rw.LanguageAlert();}
	 @Test(priority=2)
	 public void verifySelectFromStation() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectFromStation("KTYM");
	 }

	 @Test(priority=3)
	 public void verifySelectToStation() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectToStation("kollam");
	 }

	 @Test(priority=4)
	 public void verifySelectDate() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectDate();
	 }

	 @Test(priority=5)
	 public void verifySelectClass() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectClass();
	 }

	 @Test(priority=6)
	 public void verifySelectQuota() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectQuota();
	 }

	 @Test(priority=7)
	 public void verifySelectConcession() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selectConcession();
	 }

	 @Test(priority=8)
	 public void verifySelectFlexibleDate() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.selctFlexibleDate();
	 }

	 @Test(priority=9)
	 public void verifySearchButton() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.searchButton();
	 }
	 @Test(priority=10)
	 public void verifyInvalidDataSearch() throws InterruptedException, IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     Thread.sleep(3000);
	        driver.navigate().back();
		 	   Thread.sleep(1000);
	     rw1.invalidDataSearch();
	 }
	 @Test(priority = 11)
	 public void verifyScreenshotSaved() throws IOException {
	     TrainSearch rw1 = new TrainSearch(driver);
	     rw1.screenshotVerify();
	 }     
             
	    
		      
	    }
