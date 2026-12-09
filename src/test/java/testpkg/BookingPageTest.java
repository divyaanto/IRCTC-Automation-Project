package testpkg;

import java.io.IOException;


import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.BookingPage;
import pagepkg.LoginPage;
import pagepkg.TrainSearch;

public class BookingPageTest extends BaseClass {
	 @Test(priority=1)
	    public void testLogin() throws InterruptedException, IOException {
	       LoginPage rw = new LoginPage(driver);
	        rw.LanguageAlert();
	        
	        TrainSearch rw1 = new TrainSearch(driver);    
	        rw1.selectFromStation("KTYM");
	        Thread.sleep(2000);
	        rw1.selectToStation("kollam");
	        rw1.selectDate();
	        rw1.selectClass();
	        rw1.selectQuota();
	        rw1.selectConcession();
	        rw1.selctFlexibleDate();
	        rw1.searchButton();  }
	 @Test(priority = 2)
	 public void verifyTrainResultsDisplayed() {
	     BookingPage sr = new BookingPage(driver);
	     sr.verifyTrainResultsDisplayed();
	 }

	 @Test(priority = 3)
	 public void printTrainResults() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printTrainResults();
	 }

	 @Test(priority = 4)
	 public void printTrainHeadings() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printTrainHeadings();
	 }

	 @Test(priority = 5)
	 public void printDepartureAndArrivalDetails() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printDepartureAndArrivalDetails();
	 }

	 @Test(priority = 6)
	 public void printClassAndAvailabilityDetails() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printClassAndAvailabilityDetails();
	 }

	 @Test(priority = 7)
	 public void printFares() {
	     BookingPage sr = new BookingPage(driver);
	     sr.printFares();
	 }

	 @Test(priority = 8)
	 public void printTrainCount() {
	     BookingPage sr = new BookingPage(driver);
	     System.out.println("\nNumber of train results: " + sr.getTrainCount());
	 }

	 @Test(priority = 9)
	 public void clickRefresh() {
	     BookingPage sr = new BookingPage(driver);
	     sr.clickRefresh(0);
	   
	 }

	 @Test(priority = 10)
	 public void clickModifySearch() {
	     BookingPage sr = new BookingPage(driver);
	     sr.clickModifySearch();}}
	
		   
		

