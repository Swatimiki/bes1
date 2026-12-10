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
	// the workflow status chip - "Draft", "Review in Progress (Baseline)", "QA Complete (Baseline)"
	public static final By STATUSCHIP = By.xpath("//span[contains(@class,'status-chip__label')]");
	public static final By WORKFLOWSTEP = By.xpath("//span[contains(@class,'workflow-journey__step')]");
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
	// none of these fields carry an id or a name, and the floating caption is a bare <span>
	// that sits AFTER its own input - so preceding::input[1] walked onto whichever editor
	// came before it and every value landed one field out. the wrapper's title looked like
	// a good anchor but the app drops the title attribute off whichever field has focus,
	// so the locator stopped matching mid-typing. scoping by the caption is stable either way
	private static By field(String caption) {
		return By.xpath("//div[contains(@class,'dx-texteditor')][.//span[normalize-space()='" + caption
				+ "']]//input[contains(@class,'dx-texteditor-input')]");
	}

	private static By dropDownButton(String caption) {
		return By.xpath("//div[contains(@class,'dx-texteditor')][.//span[normalize-space()='" + caption
				+ "']]//div[contains(@class,'dx-dropdowneditor-button')]");
	}

	public static final By EPDCode = field("EPD Code");
	public static final By EPDDescription = field("EPD Description");
	// a datebox wraps a hidden input as well as the visible one, hence the class guard.
	// the calendar is opened with the drop-down button rather than typed into, so the
	// app's date format never has to be guessed at
	public static final By issueDate = dropDownButton("Issue Date");
	public static final By expiryDate = dropDownButton("Expiry Date");
	public static final By CALENDARNEXTMONTH = By.xpath(
			"//div[contains(@class,'dx-calendar-navigator-next-view') and not(contains(@class,'dx-state-disabled'))]");

	// the calendar only renders a window around today, so fixed dates go stale - these are worked out at run time
	private static final DateTimeFormatter CELL = DateTimeFormatter.ofPattern("yyyy/MM/dd");
	public static final By issueDateValue = By.xpath("//td[@data-value='" + LocalDate.now().format(CELL) + "']");
	public static final By expiryDateValue = By
			.xpath("//td[@data-value='" + LocalDate.now().plusMonths(1).format(CELL) + "']");
	// the carbon fields live in a collapsed accordion. the clickable part is the item
	// TITLE - the wrapper this used to point at swallows the click and nothing opens
	public static final By expandRadio = By.xpath(
			"//div[contains(@class,'dx-accordion-item-title')][.//div[contains(@class,'dx-accordion-item-title-caption')][contains(normalize-space(),'PAS2080')]]");

	// these ids are unique and stable - they only fail while the accordion above is shut,
	// because the closed body inherits visibility:hidden down onto the inputs
	public static final By a1A3Factor = By.xpath("//input[@id='projectResourceCarbA1A3Factor']");
	public static final By a4Factor = By.xpath("//input[@id='projectResourceCarbA4Factor']");
	public static final By a5_1Factor = By.xpath("//input[@id='projectResourceCarbA5_1_Factor']");
	public static final By a5_2Factor = By.xpath("//input[@id='projectResourceCarbA5_2_Factor']");
	public static final By a5_3Factor = By.xpath("//input[@id='projectResourceCarbA5_3_Factor']");
	public static final By a5_4Factor = By.xpath("//input[@id='projectResourceCarbA5_4_Factor']");
	public static final By wasteFactor = By.xpath("//input[@id='projectResCarbWasteFactor']");
	public static final By applyButton = By.xpath("//div[@role='button' and @aria-label='Apply']");

	public static final By container = By.xpath("(//div[contains(@class,'dx-scrollable-wrapper')]//div[@role='treegrid'])[1]");
	public CommonUtils commonUtils = new CommonUtils(driver);



	public void estimaterevisions() throws InterruptedException {

		try {
			// Search Project
			searchAndOpenEstimate();

			// Check Status - an estimate that is already QA Complete skips the whole
			// baseline leg and goes straight to raising the next revision
			if (isQaComplete()) {
				System.out.println("Status: QA Complete - skipping the baseline leg");
				searchAndRightClickEstimate();
			} else {
				System.out.println("Status: Not QA Complete - running the baseline leg");

				// Baseline Recalculate
				click(RECALCULATE);
				Thread.sleep(3000);
				waits.waitForClickable(RECALCULATECONFIRM);
				click(RECALCULATECONFIRM);
				System.out.println("Confirmed the recalculation");
				Thread.sleep(60000);
				System.err.println("Baseline recalculation Done");

				// Submit For QA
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

				// QA Complete - the QA check is done by the Carbon Specialist
				logout();
				loginAs("Vaishnavi.Inugurthy", "Welcome123");
				searchAndOpenEstimate();

				completeBaselineQA();

				// back to the estimator to raise the next revision
				logout();
				loginAs("meenal.singhal", "singmeen");

				searchAndRightClickEstimate();
			}

			// Manage Revision - both branches join here
			click(ManageRevisions);
			System.out.println("Opened Manage Revisions");
			Thread.sleep(5000);

			// remember what was there before, so the new revision can be told apart
			int highestRevision = waitForRevisionGrid();
			System.out.println("Highest revision before adding: CT" + highestRevision);

			click(REVISIONDROPDOWN);
			Thread.sleep(2000);
			click(ADDREVISIONITEM);
			System.out.println("Clicked on Add Revision");
			Thread.sleep(5000);

			// "Add" asks for confirmation before the revision is created
			click(ADDREVISIONSUBMIT);
			System.out.println("Submitted the new revision");

			// the grid does not always show the new row within a fixed sleep, and opening
			// too early silently lands on the previous revision
			waitForNewRevision(highestRevision);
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
			System.out.println("EPD Code / Description entered");

			click(issueDate);
			pickDateCell(issueDateValue);
			Thread.sleep(2000);
			click(expiryDate);
			pickDateCell(expiryDateValue);
			Thread.sleep(1000);
			System.out.println("Issue / Expiry dates picked");

			// the carbon fields sit in a collapsed accordion and inherit visibility:hidden
			// from it, so nothing below works until this is opened
			waits.waitForClickable(expandRadio);
			click(expandRadio);
			Thread.sleep(2000);

			enterText(a1A3Factor, "34");
			Thread.sleep(1000);
			commonUtils.scrollToElement(find(a4Factor));
			enterText(a4Factor, "55");
			Thread.sleep(1000);

			enterText(a5_1Factor, "34");
			Thread.sleep(1000);

			enterText(a5_2Factor, "55");
			Thread.sleep(1000);

			commonUtils.scrollToElement(find(a5_3Factor));
			enterText(a5_3Factor, "54");
			Thread.sleep(1000);

			enterText(a5_4Factor, "12");
			System.out.println("Carbon factors entered");

			Thread.sleep(2000);
			commonUtils.scrollToElement(find(applyButton));
			click(applyButton);
			System.out.println("Applied the EPD / carbon details");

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
		WebElement search = find(SEARCH);
		search.click();
		// the box keeps whatever the last search left in it, so typing alone would append
		search.clear();
		search.sendKeys(PROJECT_NO);

		By projectRow = By.xpath(
				"//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[text()='"
						+ PROJECT_NO + "']");
		// the filtered row can take a few seconds to render
		waits.waitForVisible(projectRow);
		Thread.sleep(2000);

		// right-clicking before the grid has settled opens no menu at all, so confirm the
		// menu is really there and try once more if it is not
		for (int attempt = 1; attempt <= 3; attempt++) {
			new Actions(driver).contextClick(find(projectRow)).perform();
			Thread.sleep(2500);

			if (!driver.findElements(VIEWESTIMATE).isEmpty() || !driver.findElements(ManageRevisions).isEmpty())
				return;

			System.out.println("Context menu did not open, retrying (" + attempt + ")");
			Thread.sleep(2000);
		}

		throw new RuntimeException("The right-click menu never opened for " + PROJECT_NO);
	}

	// a closed calendar is left behind in the DOM, so a plain locator matches the stale
	// invisible copy first and clicking it silently does nothing. everything inside a
	// calendar has to be reached through the visible one
	private boolean clickFirstVisible(By by) throws InterruptedException {
		for (WebElement e : findElements(by)) {
			if (e.isDisplayed()) {
				e.click();
				Thread.sleep(1000);
				return true;
			}
		}
		return false;
	}

	// the picker only renders a six-week window, and an expiry a month out can fall a day
	// or two past its edge, so page forward until the cell is on screen
	public void pickDateCell(By cell) throws InterruptedException {
		for (int attempt = 0; attempt < 4; attempt++) {
			if (clickFirstVisible(cell)) {
				Thread.sleep(1000);
				return;
			}
			if (!clickFirstVisible(CALENDARNEXTMONTH))
				break;
			Thread.sleep(1500);
		}
		throw new RuntimeException("No visible calendar cell for: " + cell);
	}

	// the -CT suffix counts up, so the newest revision is the highest one. returns -1 when
	// the grid holds no revisions yet
	public int highestRevisionNumber() {
		int highest = -1;

		// driver.findElements, not the BasePage helper - that one waits for presence and
		// throws when the grid is still empty, which is exactly what has to be tolerated here
		for (WebElement cell : driver.findElements(REVISIONOPEN)) {
			java.util.regex.Matcher m = java.util.regex.Pattern.compile("CT(\\d+)$").matcher(cell.getText().trim());
			if (m.find())
				highest = Math.max(highest, Integer.parseInt(m.group(1)));
		}

		return highest;
	}

	// the grid can take the best part of a minute to populate. reading the baseline before
	// it has is what made an EXISTING revision look like the newly added one, so keep
	// polling until a row shows up; -1 after that really does mean there are none
	public int waitForRevisionGrid() throws InterruptedException {
		int highest = -1;
		int previous = -2;
		int steady = 0;

		// the rows arrive a few at a time, so stopping at the first one found reads a
		// LOW number and makes an existing revision look like the new one. wait instead
		// until the highest stops climbing across several consecutive reads.
		// -1 never counts as settled - an empty grid is indistinguishable from one that
		// has not rendered yet, and treating it as settled made CT1 look newly added
		for (int i = 0; i < 32; i++) {
			highest = highestRevisionNumber();

			if (highest > -1 && highest == previous) {
				if (++steady >= 4)
					break;
			} else {
				steady = 0;
				previous = highest;
			}

			Thread.sleep(2500);
		}

		if (highest == -1)
			System.out.println("No revisions on this estimate yet");

		return highest;
	}

	// the new row can take a while to reach the grid - a fixed sleep let the run carry on
	// with the PREVIOUS revision still being the highest, so it edited the wrong one
	public void waitForNewRevision(int previousHighest) throws InterruptedException {
		for (int i = 0; i < 24; i++) {
			Thread.sleep(5000);
			int now = highestRevisionNumber();
			if (now > previousHighest) {
				System.out.println("New revision appeared: CT" + now + " (was CT" + previousHighest + ")");
				return;
			}
		}

		throw new RuntimeException(
				"The new revision never appeared in the grid - still CT" + previousHighest + " after 2 minutes");
	}

	// the grid lists every revision, so the first row is the OLDEST. the revision just
	// added is the one with the highest -CT number
	public void openLatestRevision() throws InterruptedException {
		WebElement newest = null;
		int highest = -1;

		for (WebElement cell : findElements(REVISIONOPEN)) {
			java.util.regex.Matcher m = java.util.regex.Pattern.compile("CT(\\d+)$").matcher(cell.getText().trim());
			if (m.find() && Integer.parseInt(m.group(1)) > highest) {
				highest = Integer.parseInt(m.group(1));
				newest = cell;
			}
		}

		if (newest == null)
			throw new RuntimeException("No revision rows found to open");

		String name = newest.getText().trim();
		commonUtils.scrollToElement(newest);
		Thread.sleep(1000);
		newest.click();
		System.out.println("Opened the newly added revision: " + name);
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

	// the estimate overview must already be open. the workflow chip is the status -
	// the toolbar buttons are no use for this because the app leaves them all on the page
	// and only marks them dx-state-disabled, so an absent button means nothing
	public boolean isQaComplete() {
		waits.waitForVisible(STATUSCHIP);
		String status = find(STATUSCHIP).getText().trim();
		System.out.println("Estimate status: " + status + " (" + find(WORKFLOWSTEP).getText().trim() + ")");
		// reads "QA Complete (Baseline)" on a baseline, "(Revision)" on a revision
		return status.startsWith("QA Complete");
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
			// By.xpath("//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[text()='101808.01']"));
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
					By.xpath("//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[text()='101808.01']"));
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
