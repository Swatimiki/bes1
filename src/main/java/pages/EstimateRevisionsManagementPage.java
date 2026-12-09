package pages;

import common.BasePage;
import common.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.CommonUtils;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class EstimateRevisionsManagementPage extends BasePage {

	public EstimateRevisionsManagementPage(WebDriver driver) {
		super(driver);

	}

	WaitUtils waits = new WaitUtils(driver);

	// the flow drives a baseline from Draft through to QA Complete, so it needs an estimate
	// that is still in Draft - a run cannot be repeated against the same one
	public static final String PROJECT_NO = "102122.09";

	// click the nav button itself - the inner span's class is an exact match and changes with the theme
	public static final By ESTIMATES = By.xpath("//div[@role='button' and @aria-label='Estimates']");
	public static final By SEARCH = By.xpath("//input[@placeholder='Search']");
	public static final By VIEWESTIMATE = By.xpath("//span[text()='View Estimate Overview']");

	public static final By RECALCULATE = By.xpath("//div[@title='Recalculate']");
	// the confirm button is "Recalculate anyway" when already up to date, "Recalculate" when out of date
	public static final By RECALCULATECONFIRM = By.xpath(
			"//div[contains(@class,'dx-overlay-content')]//div[@role='button' and (@aria-label='Recalculate anyway' or @aria-label='Recalculate')]");
//	public static final By YES = By.xpath("//div[@aria-label='Yes']");
//	public static final By APPLYSTANDARD = By.xpath("//div[@aria-label='Apply Standard Recalculation']");
//	public static final By THREEDOTS = By.xpath("//div[@id='section-context-menu-button']");
//	public static final By ONCOSTS = By.xpath("//span[@title='On Costs']");
//	public static final By Recalculate = By
//			.xpath("//div[@class='dx-button-content']//i[@class='dx-icon fas fa-calculator']");
	public static final By SUBMITFORBASELINEQA = By
			.xpath("//div[@role='button' and @aria-label='Submit for Baseline QA' and not(contains(@class,'dx-state-disabled'))]");
	public static final By WHOTONOTIFY = By
			.xpath("//legend[contains(@class,'recipient-picker__legend')][normalize-space()='Who to notify']");
	public static final By CARBONSPECIALIST = By
			.xpath("//li[contains(@class,'recipient-picker__row')][.//span[normalize-space()='Carbon Specialist']]//label[contains(@class,'recipient-picker__option')]");
	public static final By CARBONSPECIALISTBOX = By
			.xpath("//li[contains(@class,'recipient-picker__row')][.//span[normalize-space()='Carbon Specialist']]//input[@type='checkbox']");
	public static final By SUBMITBASELINEQAPOPUP = By
			.xpath("//div[contains(@class,'choice-popover__actions')]//div[@role='button' and @aria-label='Submit for Baseline QA' and not(contains(@class,'dx-state-disabled'))]");
	public static final By STARTREVIEW = By
			.xpath("//div[@role='button' and @aria-label='Start Review' and not(contains(@class,'dx-state-disabled'))]");
	public static final By QACOMPLETE = By
			.xpath("//div[@role='button' and @aria-label='QA Complete' and not(contains(@class,'dx-state-disabled'))]");
	public static final By QACOMPLETECONFIRM = By
			.xpath("//div[contains(@class,'choice-popover__actions')]//div[@role='button' and @aria-label='QA Complete' and not(contains(@class,'dx-state-disabled'))]");
	public static final By REVISIONDROPDOWN = By.xpath("//span[normalize-space()='Revision']");
	// the estimate-number cell opens the revision; the pencil icon only renames it
	public static final By REVISIONOPEN = By.xpath(
			"//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[contains(@class,'erm-estimate-no-cell')]");
	public static final By ADDREVISIONITEM = By
			.xpath("//div[contains(@class,'dx-overlay-content')]//div[contains(@class,'dx-item')][normalize-space()='Add']");
	public static final By ADDREVISIONSUBMIT = By
			.xpath("//div[contains(@class,'dx-overlay-content')]//div[@role='button' and @aria-label='Submit']");
	public static final By LOGOUT = By.xpath("//div[contains(@class,'dx-menu-item-content')]/span[normalize-space()='Logout']");
	public static final By USERNAME = By.xpath("//input[@placeholder='Username']");
	public static final By PASSWORD = By.xpath("//input[@placeholder='Password']");
	public static final By LOGIN = By.xpath("//div[@role='button']//div[text()='Log In']");
	public static final By ManageRevisions = By.xpath("//span[normalize-space()='Manage Revisions']");
	public static final By AddRevision = By.xpath("//span[normalize-space()='Add Revision']");
	public static final By SUBMIT = By.xpath("//span[normalize-space()='Submit']");
	public static final By CHEVRON = By.xpath("//i[contains(@class,'fa-chevron-up')]");
	public static final By NewRevisions = By.xpath("//span[normalize-space()='Estimate Number']");
	//	public static final By NEWREVISION = By
//			.xpath("//tr[contains(@class,'dx-data-row')]//td[text()='Automation_Project2-CT1']");
	public static final By SECTION = By.xpath("//label[@title='Sewerage Non Infrastructure']");
	// the section that holds PLANT TIPPER 16 TONNE - change this if the test data moves
	public static final By SITESPECIFICS = By.xpath(
			"//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))][normalize-space()='Site Specifics']");
	public static final By EXPANDALL = By.xpath("//div[@aria-label='Expand All']/div");
	public static final By SELECTFILE = By.xpath("//span[normalize-space()='Select a file']");
	public static final By Logoutdropdownarrow = By.xpath(
			"//div[contains(@class,'user-button')]//div[contains(@class,'dropdown-arrow')]");
	public static final By CLOSE = By.xpath("//div[contains(@class,'dx-closebutton')]/div");
	private static final String windowHandle = null;
	public static final By allrows = By.xpath("//tr[contains(@class,'dx-data-row')]");
	public static final By description = By.xpath("(//tbody[@role='presentation']/tr[@role='row'])[3]/td[2]");
	// public static final By LOGOUT = By.xpath("//span[normalize-space()='Select a
	// file']");
//	public static final By firstEditButton = By
//			.xpath("(//span[@title='Delete'])[1]/preceding-sibling::span[@title='Edit']/button");

	//	public static final By ELEMENT_NAME = By.xpath("//*[text()='Temporary Davit Arms inc Counterweght']");
	public static final By ResourceEditButton = By.xpath("(//td[not(contains(@class,'dx-hidden-cell'))]//*[contains(@class,'dx-icon-edit')])[1]");
	public static final By radioButton = By.xpath("(//div[@role='radiogroup']//div[@role='radio']/div)[1]");
	public static final By fileUpload = By.xpath("//input[@type='file']");
	public static final By EPDCode = By.xpath("//span[contains(text(),'EPD Code')]/preceding::input[1]");
	public static final By EPDDescription = By.xpath("//span[contains(text(),'EPD Description')]/preceding::input[1]");
	public static final By issueDate = By.xpath("//span[contains(text(),'Issue Date')]/preceding::input[1]/following::div[@role='button'][1]");
	public static final By expiryDate = By.xpath("//span[contains(text(),'Expiry Date')]/preceding::input[1]/following::div[@role='button'][1]");

	// the calendar only renders a window around today, so fixed dates go stale - these are worked out at run time
	private static final DateTimeFormatter CELL = DateTimeFormatter.ofPattern("yyyy/MM/dd");
	public static final By issueDateValue = By.xpath("//td[@data-value='" + LocalDate.now().format(CELL) + "']");
	public static final By expiryDateValue = By
			.xpath("//td[@data-value='" + LocalDate.now().plusMonths(1).format(CELL) + "']");
	public static final By expandRadio = By.xpath("(//div[@role='radiogroup']//div[@role='radio']/div)[1]/following::div[contains(@class,'dx-accordion-wrapper')][1]");
	public static final By a1A3Factor = By.xpath("//input[@id='projectResourceCarbA1A3Factor']");
	public static final By a4Factor = By.xpath("//input[@id='projectResourceCarbA4Factor']");
	public static final By a5_1Factor = By.xpath("//input[@id='projectResourceCarbA5_1_Factor']");
	public static final By a5_2Factor = By.xpath("//input[@id='projectResourceCarbA5_2_Factor']");
	public static final By a5_3Factor = By.xpath("//input[@id='projectResourceCarbA5_3_Factor']");
	public static final By applyButton = By.xpath("//div[@aria-label='Apply']");
	public static final By container = By.xpath("(//div[contains(@class,'dx-scrollable-wrapper')]//div[@role='treegrid'])[1]");
	public CommonUtils commonUtils = new CommonUtils(driver);



	public void estimaterevisions() throws InterruptedException {

		try {
			waits.waitForVisible(ESTIMATES);
			System.out.println("I am on Estimates page");
			click(ESTIMATES);
			System.out.println("Clicked on Estimates");
			Thread.sleep(3000);
			waits.waitForClickable(SEARCH);
			click(SEARCH);
			find(SEARCH).sendKeys(PROJECT_NO);
			System.out.println("Entered estimates");
			Thread.sleep(3000);
			WebElement PROJECTNO = driver.findElement(By.xpath(
					"//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='3' and not(contains(@class,'dx-hidden-cell'))]//span[text()='"
							+ PROJECT_NO + "']"));
			waits.waitForVisible(PROJECTNO);
			Actions actions = new Actions(driver);
			actions.contextClick(PROJECTNO).perform();
			click(VIEWESTIMATE);
			System.out.println("Opened View Estimate Overview");
			// actions.sendKeys(Keys.ARROW_DOWN).perform();
			// actions.sendKeys(Keys.ENTER).perform();
			click(RECALCULATE);
			Thread.sleep(3000);
			waits.waitForClickable(RECALCULATECONFIRM);
			click(RECALCULATECONFIRM);
			System.out.println("Confirmed the recalculation");
			Thread.sleep(60000);
			System.err.println("Baseline recalculation Done");

			waits.waitForClickable(SUBMITFORBASELINEQA);
			click(SUBMITFORBASELINEQA);
			System.out.println("Clicked on Submit for Baseline QA");
			Thread.sleep(3000);

			waits.waitForVisible(WHOTONOTIFY);
			System.out.println("Who to notify pop-up displayed");

			waits.waitForClickable(CARBONSPECIALIST);
			click(CARBONSPECIALIST);
			System.out.println("Carbon Specialist checkbox selected: " + find(CARBONSPECIALISTBOX).isSelected());
			Thread.sleep(2000);

			click(SUBMITBASELINEQAPOPUP);
			System.out.println("Submitted for Baseline QA");
			Thread.sleep(5000);

			// the QA check is done by the Carbon Specialist
			logout();
			loginAs("Vaishnavi.Inugurthy", "Welcome123");
			searchAndOpenEstimate();

			completeBaselineQA();

			// back to the estimator to raise the next revision
			logout();
			loginAs("meenal.singhal", "singmeen");

			searchAndRightClickEstimate();
			click(ManageRevisions);
			System.out.println("Opened Manage Revisions");
			Thread.sleep(5000);

			click(REVISIONDROPDOWN);
			Thread.sleep(2000);
			click(ADDREVISIONITEM);
			System.out.println("Clicked on Add Revision");
			Thread.sleep(5000);

			// "Add" asks for confirmation before the revision is created
			click(ADDREVISIONSUBMIT);
			System.out.println("Submitted the new revision");
			Thread.sleep(10000);

			openLatestRevision();

			// recalculate the revision - same flow as the baseline
			click(RECALCULATE);
			Thread.sleep(3000);
			waits.waitForClickable(RECALCULATECONFIRM);
			click(RECALCULATECONFIRM);
			System.out.println("Confirmed the recalculation");
			Thread.sleep(120000);
			System.err.println("Revision recalculation Done");

			// open the section that holds the resource
			waits.waitForClickable(SITESPECIFICS);
			click(SITESPECIFICS);
			System.out.println("Opened the Site Specifics section");
			Thread.sleep(8000);

			waits.waitForClickable(EXPANDALL);
			click(EXPANDALL);
			System.out.println("Expanded all sections");
			Thread.sleep(8000);

			// existing flow - edit the resource and fill in the EPD / carbon details
			openResourceForEdit("PLANT TIPPER 16 TONNE");

			waits.waitForClickable(radioButton);
			click(radioButton);
			Thread.sleep(1000);

			find(fileUpload).sendKeys(new File("src/test/resources/testdata/BES.pdf").getAbsolutePath());
			System.out.println("Uploaded EPD document");

			waits.waitForClickable(EPDCode);
			enterText(EPDCode, "3");
			Thread.sleep(1000);
			enterText(EPDDescription, "Test");

			click(issueDate);
			click(issueDateValue);
			Thread.sleep(2000);
			click(expiryDate);
			click(expiryDateValue);
			Thread.sleep(1000);

			click(expandRadio);

			enterText(a1A3Factor, "34");
			Thread.sleep(1000);
			commonUtils.scrollToElement(find(a4Factor));
			enterText(a4Factor, "55");
			Thread.sleep(1000);

			enterText(a5_1Factor, "34");
			Thread.sleep(1000);

			enterText(a5_2Factor, "55");
			Thread.sleep(1000);

			enterText(a5_3Factor, "54");

			Thread.sleep(2000);
			click(applyButton);
			System.out.println("Applied the EPD / carbon details");

			// waits.waitForVisible(THREEDOTS);
			// click(THREEDOTS);
			// waits.waitForVisible(ONCOSTS);
			// click(ONCOSTS);
			// Thread.sleep(3000);
			// click(Recalculate);
			// Thread.sleep(1000);
			// click(YES);
			// Thread.sleep(2000);
			// click(APPLYSTANDARD);
			// Thread.sleep(80000);
			// System.err.println("OnCosts recalculation Done");
			// waits.waitForVisible(COMPLETE);
			// click(COMPLETE);
			// click(YES);
			// click(RequestAuthorization);
			// Thread.sleep(3000);
			// switchToWindow(driver, myWindowsList.get(1));
			// driver.switchTo().window(windowHandle);

			// click(CLOSE);

			// actions.sendKeys(Keys.ARROW_DOWN).perform();
			// actions.sendKeys(Keys.ENTER).perform();

		} catch (Exception e) {
			System.err.println(e.getLocalizedMessage());
		}
	}

	public void logout() throws InterruptedException {
		click(Logoutdropdownarrow);
		Thread.sleep(2000);
		click(LOGOUT);
		System.out.println("Logged out");
		Thread.sleep(5000);
	}

	public void loginAs(String username, String password) throws InterruptedException {
		find(USERNAME).sendKeys(username);
		find(PASSWORD).sendKeys(password);
		Thread.sleep(2000);
		click(LOGIN);
		System.out.println("Logged in as " + username);
		Thread.sleep(8000);
	}

	public void searchAndRightClickEstimate() throws InterruptedException {
		waits.waitForVisible(ESTIMATES);
		click(ESTIMATES);
		Thread.sleep(3000);
		waits.waitForClickable(SEARCH);
		click(SEARCH);
		find(SEARCH).sendKeys(PROJECT_NO);
		Thread.sleep(3000);
		WebElement project = driver.findElement(By.xpath(
				"//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='3' and not(contains(@class,'dx-hidden-cell'))]//span[text()='"
						+ PROJECT_NO + "']"));
		new Actions(driver).contextClick(project).perform();
		Thread.sleep(2000);
	}

	public void openLatestRevision() throws InterruptedException {
		commonUtils.scrollToElement(find(REVISIONOPEN));
		Thread.sleep(1000);
		click(REVISIONOPEN);
		System.out.println("Opened the revision");
		Thread.sleep(10000);
	}

	public void openResourceForEdit(String resourceName) throws InterruptedException {
		// the items grid is virtualised, so the row only exists once it has been filtered for
		WebElement search = find(SEARCH);
		search.click();
		search.clear();
		search.sendKeys(resourceName);
		Thread.sleep(8000);

		// the edit icon sits in the pinned column - a different <tr> from the description -
		// so the two rows are tied together by aria-rowindex
		String rowIndex = null;

		for (WebElement row : findElements(allrows)) {
			if (row.getText().contains(resourceName)) {
				rowIndex = row.getAttribute("aria-rowindex");
				break;
			}
		}

		if (rowIndex == null)
			throw new RuntimeException("Resource not found in this section: " + resourceName);

		click(By.xpath("//tr[contains(@class,'dx-data-row') and @aria-rowindex='" + rowIndex
				+ "']//td[not(contains(@class,'dx-hidden-cell'))]//*[contains(@class,'dx-icon-edit')]"));
		System.out.println("Opened resource for edit: " + resourceName);
		Thread.sleep(8000);
	}

	public void completeBaselineQA() throws InterruptedException {
		waits.waitForClickable(STARTREVIEW);
		click(STARTREVIEW);
		System.out.println("Clicked on Start Review");
		Thread.sleep(5000);

		waits.waitForClickable(QACOMPLETE);
		click(QACOMPLETE);
		System.out.println("Clicked on QA Complete");
		Thread.sleep(3000);

		// QA Complete asks for confirmation in a pop-up
		waits.waitForClickable(QACOMPLETECONFIRM);
		click(QACOMPLETECONFIRM);
		System.out.println("Confirmed QA Complete");
		Thread.sleep(8000);
	}

	public void searchAndOpenEstimate() throws InterruptedException {
		searchAndRightClickEstimate();
		click(VIEWESTIMATE);
		System.out.println("Opened View Estimate Overview");
		Thread.sleep(9000);
	}

	List<String> myWindowsList;

	public List<String> switchtocurrentwindow(WebDriver driver) throws InterruptedException {
		isPageReady(driver);
		System.err.println(driver.getWindowHandles());
		Set<String> myWindows = driver.getWindowHandles();
		myWindowsList = new ArrayList<>(myWindows);
		switchToWindow(driver, myWindowsList.get(2));
		isPageReady(driver);
		Thread.sleep(1500);
		return myWindowsList;
	}

	private void isPageReady(WebDriver driver) {
		// TODO Auto-generated method stub

	}

	private void switchToWindow(WebDriver driver, String string) {
		// TODO Auto-generated method stub

	}

	public static final By NO = By.xpath("//span[normalize-space()='No']");

	public void Authorization() {

		try {

			Thread.sleep(4000);
			click(Logoutdropdownarrow);

			System.out.println("Enetered into Authorization method");
			WebElement dropdown = driver.findElement(
					By.xpath("//div[contains(@class,'dx-menu-item-content')]/span[normalize-space()='Logout']"));
			dropdown.click();

			WebElement Username = driver.findElement(By.xpath("//input[@placeholder='Username']"));
			Username.sendKeys("nikita.kature");

			WebElement Password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
			Password.sendKeys("Welcome123");

			Thread.sleep(2000);
			WebElement Login = driver.findElement(By.xpath("//div[@role='button']//div[text()='Log In'] "));
			Login.click();

			waits.waitForVisible(ESTIMATES);
			System.out.println("I am on Estimates page");

			click(ESTIMATES);

			System.out.println("Clicked on Estimates");
			Thread.sleep(3000);
			waits.waitForClickable(SEARCH);
			click(SEARCH);
			find(SEARCH).sendKeys("101808.01");
			// System.err.println("Entered estimates");
			// Thread.sleep(2000);
			// WebElement PROJECTNO = driver.findElement(
			// By.xpath("//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='3' and not(contains(@class,'dx-hidden-cell'))]//span[text()='101808.01']"));
			// waits.waitForVisible(PROJECTNO);
			// Actions actions = new Actions(driver);
			// actions.contextClick(PROJECTNO).perform();
			// click(VIEWESTIMATE);
			// click(Authorize);
			// driver.navigate().back();
			// click(NO);
			// waits.waitForVisible(SEARCH);
			// click(SEARCH);
			// find(SEARCH).sendKeys("101808.01");
			// System.err.println("Entered estimates");
			Thread.sleep(3000);
			WebElement PROJECTNO1 = driver.findElement(
					By.xpath("//tr[contains(@class,'dx-data-row')]//td[@aria-colindex='3' and not(contains(@class,'dx-hidden-cell'))]//span[text()='101808.01']"));
			waits.waitForVisible(PROJECTNO1);
			Actions actions1 = new Actions(driver);
			actions1.contextClick(PROJECTNO1).perform();
			click(ManageRevisions);
			click(AddRevision);
			Thread.sleep(2000);
			click(SUBMIT);
			Thread.sleep(8000);
			click(CHEVRON);
			selectProject();
			Thread.sleep(2000);
			click(description);
			Thread.sleep(4000);

			waits.waitForClickable(EXPANDALL);
			click(EXPANDALL);
			// click(NEWREVISION);
			// click(SECTION);
			Thread.sleep(3000);

			commonUtils.scrollToElement(driver.findElement(By.xpath("//*[text()='Temporary Davit Arms inc Counterweght']")));
			//	commonUtils.scrollToMiddle();
			commonUtils.scrollToElement(find(ResourceEditButton));

//			commonUtils.scrollToElementInGrid(find(container), find(firstEditButton));

			Thread.sleep(1000);

			click(ResourceEditButton);

			waits.waitForClickable(radioButton);
			click(radioButton);
			Thread.sleep(1000);

			find(fileUpload).sendKeys("C:\\Users\\vuswaroo\\Downloads\\BES.pdf");

			waits.waitForClickable(EPDCode);
			enterText(EPDCode, "3");
			Thread.sleep(1000);
			enterText(EPDDescription, "Test");

			click(issueDate);
			click(issueDateValue);
			Thread.sleep(2000);
			click(expiryDate);
			click(expiryDateValue);
			Thread.sleep(1000);

			click(expandRadio);

			enterText(a1A3Factor, "34");
			Thread.sleep(1000);
			commonUtils.scrollToElement(find(a4Factor));
			enterText(a4Factor, "55");
			Thread.sleep(1000);

			enterText(a5_1Factor, "34");
			Thread.sleep(1000);

			enterText(a5_2Factor, "55");
			Thread.sleep(1000);

			enterText(a5_3Factor, "54");

			Thread.sleep(2000);
			click(applyButton);

		} catch (Exception e) {
			System.err.println(e.getLocalizedMessage());

		}

	}

	void selectProject() {
		try {

			CommonUtils utils = new CommonUtils(driver);
			int noOfRows = findElements(allrows).size();
			int row = utils.getRandomNumber(noOfRows);
//			String xpath = String.format("(//tr[contains(@class,'dx-data-row')][%d]/td[3])", row);
			String xpath = "(//tr[contains(@class,'dx-data-row')][1]/td[3])";
			click(By.xpath(xpath));
			System.err.println("select project completed");

		} catch (Exception e) {
			System.err.println("select project not completed");
			System.err.println(e.getLocalizedMessage());

		}
	}

	public void CreateRevision() {
		// TODO Auto-generated method stub
	}

}
