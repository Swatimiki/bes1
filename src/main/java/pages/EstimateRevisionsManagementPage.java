package pages;

import common.BasePage;
import common.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.CommonUtils;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
	// "Revision" exists twice on this page: the toolbar button that holds the menu, and the
	// menu item inside it that owns the submenu. both have to be opened, in that order
	public static final By REVISIONMENU = By
			.xpath("//div[contains(@class,'dx-menu-item')][.//span[normalize-space()='Revision']]");
	public static final By REVISIONDROPDOWN = By
			.xpath("//div[contains(@class,'dx-menu-item-content')][.//span[normalize-space()='Revision']]");
	// the estimate-number cell opens the revision; the pencil icon only renames it
	public static final By REVISIONOPEN = By.xpath(
			"//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[contains(@class,'erm-estimate-no-cell')]");
	// the Revision submenu holds "Add" and "Duplicate". it renders as a dx-submenu, NOT
	// inside dx-overlay-content, which is why scoping it to an overlay found nothing.
	// kept deliberately loose - menu text, item content or a plain span all match, so the
	// exact wrapper the app uses does not matter
	public static final By ADDREVISIONITEM = By.xpath(
			"//span[contains(@class,'dx-menu-item-text') and normalize-space()='Add']"
					+ " | //div[contains(@class,'dx-menu-item-content')][normalize-space()='Add']"
					+ " | //div[contains(@class,'dx-item-content')][normalize-space()='Add']"
					+ " | //li[contains(@class,'dx-menu-item')][normalize-space()='Add']");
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
	// the section that holds PLANT TIPPER 16 TONNE - change this if the test data moves
	public static final By SITESPECIFICS = By.xpath(
			"//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))][normalize-space()='Site Specifics']");
	public static final By EXPANDALL = By.xpath("//div[@aria-label='Expand All']/div");
	public static final By Logoutdropdownarrow = By.xpath(
			"//div[contains(@class,'user-button')]//div[contains(@class,'dropdown-arrow')]");
	public static final By allrows = By.xpath("//tr[contains(@class,'dx-data-row')]");
	public static final By description = By.xpath("(//tbody[@role='presentation']/tr[@role='row'])[3]/td[2]");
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
	// the same two dateboxes, but the INPUT rather than the calendar button - the only way
	// to tell whether the date the calendar was clicked for actually landed in the field
	public static final By issueDateInput = field("Issue Date");
	public static final By expiryDateInput = field("Expiry Date");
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
	public static final By applyButton = By.xpath("//div[@role='button' and @aria-label='Apply']");
	// Carbon Override Notes pop-up, shown after Apply when the carbon factors were typed in.
	// the picker is a multi-select tag box: clicking it drops a checkbox list down OVER the
	// Submit button, so the list has to be dismissed before Submit can be reached
	public static final String SELECTED_NOTE = "SW Override";
	public static final By CARBON_OVERRIDE_BOX = By.xpath("//input[@placeholder='Select carbon override notes...']");
	public static final By CARBON_OVERRIDE_OPTION = By.xpath(
			"//div[contains(@class,'dx-list-item')][.//*[normalize-space()='" + SELECTED_NOTE
					+ "'] or normalize-space()='" + SELECTED_NOTE + "']");
	public static final By CARBON_OVERRIDE_TITLE = By
			.xpath("//*[contains(@class,'dx-popup-title')][contains(normalize-space(),'Carbon Override Notes')]");
	// scoped to the overlay: an unscoped aria-label='Submit' also matches the Add Revision
	// dialog's button, and DevExtreme leaves closed overlays in the DOM
	public static final By CARBON_OVERRIDE_SUBMIT = By
			.xpath("//div[contains(@class,'dx-overlay-content')]//div[@role='button' and @aria-label='Submit']");
	// "Apply this change to all instances of this Resource in the Project?" - answer No, so
	// only the resource being edited is touched
	public static final By APPLY_TO_ALL_NO = By.xpath(
			"//div[contains(@class,'dx-button')][.//span[contains(@class,'dx-button-text') and normalize-space()='No']]");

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
				recalculate(60000);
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
			// the click alone proves nothing, so wait for the page's own toolbar to appear
			// before anything else - otherwise a failed navigation only shows up later as a
			// confusing "no such element" on the Revision dropdown
			waits.waitForVisible(REVISIONDROPDOWN);
			System.out.println("Opened Manage Revisions");
			Thread.sleep(3000);

			// remember what was there before, so the new revision can be told apart
			int highestRevision = waitForRevisionGrid();
			System.out.println("Highest revision before adding: CT" + highestRevision);

			openRevisionSubmenu();
			find(ADDREVISIONITEM).click();
			System.out.println("Clicked on Add Revision");
			Thread.sleep(5000);

			// "Add" asks for confirmation before the revision is created
			click(ADDREVISIONSUBMIT);
			System.out.println("Submitted the new revision");

			// the grid does not always show the new row within a fixed sleep, and opening
			// too early silently lands on the previous revision
			waitForNewRevision(highestRevision);
			openLatestRevision();

			// recalculate the revision - same flow as the baseline, but it takes longer
			recalculate(120000);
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
			ClassLoader classLoader = getClass().getClassLoader();
			File file = new File(classLoader.getResource("Release_Notes_FAT3_R6_Contractor_Submission_Workflow.pdf").toURI());

			find(fileUpload).sendKeys(file.getAbsolutePath());

			//find(fileUpload).sendKeys(new File("C:\\Users\\swattrip\\Downloads\\Release_Notes_FAT3_R6_Contractor_Submission_Workflow.pdf").getAbsolutePath());
			System.out.println("Uploaded EPD document");

			waits.waitForClickable(EPDCode);
			// the editors stay read-only while the uploaded document is still being
			// processed, and anything typed into them in that state is silently dropped
			waitForUploadToSettle();

			// the carbon fields are filled FIRST on purpose. opening the PAS2080 accordion
			// and committing the first factor re-binds the whole form, which wiped the EPD
			// code, description and issue date that used to be entered before this point
			//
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

			// the EPD block is filled last, because entering the carbon factors redraws
			// the form and used to wipe whatever was typed above it
			enterEpdDetails();

			Thread.sleep(2000);
			commonUtils.scrollToElement(find(applyButton));
			click(applyButton);
			System.out.println("Applied the EPD / carbon details");
			Thread.sleep(5000);

			// typing carbon factors by hand makes the app ask for an override note
			carbonOverrideNotes();

		} catch (Exception e) {
			// printing and swallowing made every run report "OK (1 test)" no matter what
			// broke, so genuine failures only showed up by reading the log
			throw new RuntimeException("estimaterevisions failed: " + e.getMessage(), e);
		}
	}

	// a real mouse move then click. BasePage.click() falls back to a JavaScript click, which
	// DevExtreme ignores because it listens for pointer events, so menus stay shut
	public void clickWithMouse(By locator) throws InterruptedException {
		new Actions(driver).moveToElement(find(locator)).pause(java.time.Duration.ofMillis(600)).click().perform();
		Thread.sleep(1500);
	}

	// Revision menu -> Revision dropdown -> Add. the submenu items are only rendered once
	// the dropdown is actually open, so each step is checked before moving on. clicking the
	// same element twice closes it again, hence the early return
	public void openRevisionSubmenu() throws InterruptedException {
		// this is the exact sequence that works by hand: HOVER the menu item, then a plain
		// element click on its content div. an Actions click or a JavaScript click both
		// leave the submenu shut, and clicking twice toggles it closed again
		new Actions(driver).moveToElement(find(REVISIONMENU)).perform();
		System.out.println("Hovered the Revision menu");
		Thread.sleep(1500);

		find(REVISIONDROPDOWN).click();
		System.out.println("Clicked the Revision dropdown");
		Thread.sleep(2500);

		if (driver.findElements(ADDREVISIONITEM).isEmpty())
			throw new RuntimeException("The Revision submenu never rendered its Add item");

		System.out.println("The Revision submenu is open");
	}

	// Recalculate is a two-step action: the toolbar button opens a confirm popover. the
	// baseline and the revision both use this, they only differ in how long the server takes
	public void recalculate(int settleMillis) throws InterruptedException {
		click(RECALCULATE);
		Thread.sleep(3000);
		waits.waitForClickable(RECALCULATECONFIRM);
		click(RECALCULATECONFIRM);
		System.out.println("Confirmed the recalculation");
		Thread.sleep(settleMillis);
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
		// findElements here is the BasePage one, which waits for presence - right for a
		// calendar that is still rendering, wrong for a pop-up that may never appear
		try {
			return clickVisibleIn(findElements(by));
		} catch (Exception notPresent) {
			return false;
		}
	}

	// no waiting: use this where the element is genuinely optional
	private boolean clickIfVisible(By by) throws InterruptedException {
		return clickVisibleIn(driver.findElements(by));
	}

	private boolean clickVisibleIn(java.util.List<WebElement> elements) throws InterruptedException {
		for (WebElement e : elements) {
			if (e.isDisplayed()) {
				e.click();
				Thread.sleep(1000);
				return true;
			}
		}
		return false;
	}

	// the four fields above the Carbon Factors bar. kept together and callable twice so the
	// flow can put them back after the form re-binds - each step is a no-op when the value
	// is already in place, so a second call costs nothing when nothing was cleared
	public void enterEpdDetails() throws InterruptedException {

		enterTextVerified(EPDCode, "3");
		enterTextVerified(EPDDescription, "Test");
		System.out.println("EPD Code / Description entered");

		pickDateVerified(issueDate, issueDateInput, issueDateValue);
		pickDateVerified(expiryDate, expiryDateInput, expiryDateValue);
		System.out.println("Issue / Expiry dates picked");
	}

	// the upload keeps the EPD editors read-only while the document is processed. a
	// read-only DevExtreme input still accepts sendKeys without complaining, it just throws
	// the keystrokes away - which is why EPD Code and Description came out empty with no error
	public void waitForUploadToSettle() throws InterruptedException {
		for (int i = 0; i < 24; i++) {
			WebElement input = find(EPDCode);
			if (input.isEnabled() && input.getAttribute("readonly") == null) {
				Thread.sleep(1000);
				return;
			}
			Thread.sleep(2500);
		}

		System.out.println("The EPD Code field never reported itself writable - carrying on anyway");
	}

	// the xpath matches a hidden input as well as the one on screen, so always take the
	// visible one - typing into the hidden one reads back fine but shows nothing
	private WebElement visibleInput(By locator) {
		for (WebElement input : driver.findElements(locator))
			if (input.isDisplayed())
				return input;

		throw new RuntimeException("No visible input for: " + locator);
	}

	private String valueOf(By locator) {
		String value = visibleInput(locator).getAttribute("value");
		return value == null ? "" : value.trim();
	}

	// type the value, and if the box is still empty set it through JavaScript instead.
	// sendKeys only changes the DOM, which Angular ignores, so the value disappeared again
	// on the next redraw. the events below are what tell Angular the value changed
	public void enterTextVerified(By locator, String value) throws InterruptedException {
		WebElement input = visibleInput(locator);
		input.click();
		input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		input.sendKeys(value);
		input.sendKeys(Keys.TAB);
		Thread.sleep(1500);

		if (!value.equals(valueOf(locator))) {
			System.out.println("Typing was ignored, setting the value with JavaScript");

			((JavascriptExecutor) driver).executeScript(
					"var input = arguments[0], value = arguments[1];"
							+ "Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value')"
							+ "      .set.call(input, value);"
							+ "input.dispatchEvent(new Event('input',  { bubbles: true }));"
							+ "input.dispatchEvent(new Event('change', { bubbles: true }));",
					visibleInput(locator), value);
			Thread.sleep(1500);
		}

		String actual = valueOf(locator);
		if (!value.equals(actual))
			throw new RuntimeException("Could not set '" + value + "' - the box reads [" + actual + "]");

		System.out.println("Entered " + value);
	}

	// clicking a calendar cell proves nothing on its own, so check the box afterwards
	public void pickDateVerified(By dropDown, By input, By cell) throws InterruptedException {
		if (!valueOf(input).isEmpty())
			return;

		click(dropDown);
		Thread.sleep(1500);
		pickDateCell(cell);
		Thread.sleep(1500);

		if (valueOf(input).isEmpty())
			throw new RuntimeException("The date could not be set: " + input);

		System.out.println("Date set to " + valueOf(input));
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

	// revisions are named like "102122.10-CT1"; -1 means the cell carries no CT suffix
	private static final java.util.regex.Pattern CT_SUFFIX = java.util.regex.Pattern.compile("CT(\\d+)$");

	private int revisionNumberOf(WebElement cell) {
		java.util.regex.Matcher m = CT_SUFFIX.matcher(cell.getText().trim());
		return m.find() ? Integer.parseInt(m.group(1)) : -1;
	}

	// the -CT suffix counts up, so the newest revision is the highest one. returns -1 when
	// the grid holds no revisions yet
	public int highestRevisionNumber() {
		int highest = -1;

		// driver.findElements, not the BasePage helper - that one waits for presence and
		// throws when the grid is still empty, which is exactly what has to be tolerated here
		for (WebElement cell : driver.findElements(REVISIONOPEN))
			highest = Math.max(highest, revisionNumberOf(cell));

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
			int number = revisionNumberOf(cell);
			if (number > highest) {
				highest = number;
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

	// filters the items grid down to one resource and returns its aria-rowindex. the grid is
	// virtualised, so the row only exists in the DOM once it has been searched for
	public String findResourceRow(String resourceName) throws InterruptedException {
		WebElement search = find(SEARCH);
		search.click();
		search.clear();
		search.sendKeys(resourceName);
		Thread.sleep(8000);

		for (WebElement row : findElements(allrows)) {
			if (row.getText().contains(resourceName))
				return row.getAttribute("aria-rowindex");
		}

		throw new RuntimeException("Resource not found in this section: " + resourceName);
	}

	// the pinned action column is a DIFFERENT <tr> from the one holding the description, so
	// any icon for a resource has to be reached through that row's aria-rowindex
	private By iconInRow(String rowIndex, String iconClass) {
		return By.xpath("//tr[contains(@class,'dx-data-row') and @aria-rowindex='" + rowIndex
				+ "']//td[not(contains(@class,'dx-hidden-cell'))]//*[contains(@class,'" + iconClass + "')]");
	}

	public void openResourceForEdit(String resourceName) throws InterruptedException {
		String rowIndex = findResourceRow(resourceName);
		click(iconInRow(rowIndex, "dx-icon-edit"));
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

	// After Apply the app can show up to three things, and which of them appear depends on
	// whether the resource already carried an EPD. Every step goes through the visible copy
	// only - DevExtreme leaves closed overlays behind, and clicking a stale one does nothing.
	public void carbonOverrideNotes() throws InterruptedException {
		// 1. open the note picker
		if (!clickIfVisible(CARBON_OVERRIDE_BOX)) {
			System.out.println("No Carbon Override Notes pop-up appeared - nothing to do");
			return;
		}
		System.out.println("Opened the Carbon Override Notes box");
		Thread.sleep(2500);

		// 2. tick the note. the list is a set of checkboxes, so this toggles rather than picks
		if (!clickFirstVisible(CARBON_OVERRIDE_OPTION))
			throw new RuntimeException("The override note '" + SELECTED_NOTE + "' was not in the list");
		System.out.println("Ticked the override note: " + SELECTED_NOTE);
		Thread.sleep(1500);

		// 3. the dropdown covers Submit, so close it by clicking the dialog's own title
		clickIfVisible(CARBON_OVERRIDE_TITLE);
		Thread.sleep(1500);

		if (!clickFirstVisible(CARBON_OVERRIDE_SUBMIT))
			throw new RuntimeException("The Carbon Override Notes pop-up had no reachable Submit button");
		System.out.println("Submitted the Carbon Override Notes");
		Thread.sleep(4000);

		// 4. "Apply this change to all instances of this Resource in the Project?" -> No,
		// so the change stays on the resource being edited
		if (clickIfVisible(APPLY_TO_ALL_NO)) {
			System.out.println("Answered No to applying the change to every instance");
			Thread.sleep(4000);
		}
	}

	public void searchAndOpenEstimate() throws InterruptedException {
		searchAndRightClickEstimate();
		click(VIEWESTIMATE);
		System.out.println("Opened View Estimate Overview");
		Thread.sleep(9000);
	}

}
