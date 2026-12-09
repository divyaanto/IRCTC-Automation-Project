package pagepkg;


import java.util.List;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;




public class BookingPage {
	WebDriver driver;
	 Actions act;
   
	
	 // One train result card
	    @FindBy(css = "div.bull-back.border-all app-train-avl-enq")
	    public List<WebElement> trainContainers;

	    // Train name and number
	    @FindBy(css = "div.train-heading strong")
	    public List<WebElement> trainHeadings;

	    // Departure, arrival, and journey details
	    @FindBy(css = ".col-xs-5.no-pad, .col-xs-3")
	    public List<WebElement> departureElements;

	    // Modify Search button
	    @FindBy(xpath =
	        "//button[contains(normalize-space(.), 'Modify Search') " +
	        "or contains(normalize-space(.), 'Modify')]" +
	        " | //*[contains(@class, 'modify-search')]")
	    public WebElement modifySearchBtn;

	    // Refresh icons shown for train classes
	    @FindBy(css = ".fa-repeat, .fa-refresh")
	    public List<WebElement> refreshButtons;

	    // Availability and class information
	    @FindBy(css =
	        "div.pre-avail, app-train-avl-enq table td, .col-xs-12 .train-type")
	    public List<WebElement> classBoxes;

	    // Fare elements containing the rupee symbol
	    @FindBy(xpath =
	        "//*[contains(@class, 'fare') or self::strong or self::span]" +
	        "[contains(., '₹')]")
	    public List<WebElement> fareElements;

	   
              public BookingPage(WebDriver driver) {
	 	        this.driver = driver;
	 	        this.act=new Actions(driver);
	 	        PageFactory.initElements(driver, this);
	 	    }
              public void verifyTrainResultsDisplayed() {
            	    Assert.assertTrue(
            	        trainContainers.size() > 0,
            	        "No train result cards were found."
            	    );
            	}	   
// Print each entire train card, including its displayed details
public void printTrainResults() {
    for (int i = 0; i < trainContainers.size(); i++) {
        System.out.println("\nTrain result " + (i + 1));
        System.out.println(trainContainers.get(i).getText());
    }
}

public void printTrainHeadings() {
    System.out.println("\nTrain names:");
    printElementTexts(trainHeadings);
}

public void printDepartureAndArrivalDetails() {
    System.out.println("\nJourney details:");
    printElementTexts(departureElements);
}

public void printClassAndAvailabilityDetails() {
    System.out.println("\nClass and availability details:");
    printElementTexts(classBoxes);
}

public void printFares() {
    System.out.println("\nFares:");
    printElementTexts(fareElements);
}
    


public int getTrainCount() {
    return trainContainers.size();
}

public void clickRefresh(int index) {
	 Assert.assertTrue(
	            index >= 0 && index < refreshButtons.size(),
	            "Refresh icon index is out of range."
	        );
    refreshButtons.get(index).click();
}

public void clickModifySearch() {
	Assert.assertTrue(
            modifySearchBtn.isDisplayed(),
            "Modify Search button is not displayed."
        );

    modifySearchBtn.click();
    
 }
private void printElementTexts(List<WebElement> elements) {
    for (WebElement element : elements) {
        String text = element.getText().trim();

        if (!text.isEmpty()) {
            System.out.println(text);
        }}}
}

	 	 