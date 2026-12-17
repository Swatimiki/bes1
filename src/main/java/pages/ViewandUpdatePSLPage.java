package pages;

import common.BasePage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import common.WaitUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.CommonUtils;


public class ViewandUpdatePSLPage extends BasePage {

    private CommonUtils commonUtils = new CommonUtils(driver);

    public ViewandUpdatePSLPage(WebDriver driver) {
        super(driver);
    }

    protected WaitUtils waits = new WaitUtils(driver);

    // the estimate this flow runs against - change it here, not in the xpath below
    public static final String PROJECT_NO = "102335.01";

    // the end to end flow: Estimates -> search -> right click the row -> Manage Revisions
    // -> Project-Specific Library -> View/Update
    public static final By ESTIMATES = By.xpath("//div[@role='button' and @aria-label='Estimates']");
    public static final By PROJECT_ROW = By.xpath("//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[text()='" + PROJECT_NO + "']");
    public static final By SEARCH = By.xpath("//input[@placeholder='Search']");
    public static final By MANAGE_REVISIONS = By.xpath("//span[normalize-space()='Manage Revisions']");
    public static final By PSL_SECTION_TAB = By.xpath("//div[@role='menuitem']//span[normalize-space()='Project-Specific Library']");
    // the resource this flow updates. it is matched by description rather than by row number -
    // the library is shared and rows move, so aria-rowindex='1' updated whichever resource
    // happened to be on top that day
    public static final String PSL_RESOURCE = "TRADES CIVILS BANKSMAN";
    public static final By VIEW_UPDATE_BUTTON = By.xpath(
            "//tr[contains(@class,'dx-data-row')][.//td[normalize-space()='" + PSL_RESOURCE + "']]"
                    + "//div[@role='button' and @aria-label='View/Update']");
    // the green 'i' in the first column of that row. the app only draws it when the resource
    // has a carbon factor in the Contractor's Dynamic Carbon Library
    public static final By RESOURCE_INFO_ICON = By.xpath(
            "//tr[contains(@class,'dx-data-row')][.//td[normalize-space()='" + PSL_RESOURCE + "']]"
                    + "//div[@role='button' and @aria-label='info']");


    public static final By EPDCode = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='EPD Code']]//input[@type='text']");
    public static final By EPDDescription = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='EPD Description']]//input[@type='text']");
    public static final By issueDateInput = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='Issue Date']]//input[@type='text']");
    public static final By expiryDateInput = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='Expiry Date']]//input[@type='text']");
    public static final By a1A3Factor = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='A1-A3 GWP KgCO2e']]//input[@type='text']");
    public static final By a4Factor = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='A4 GWP KgCO2e']]//input[@type='text']");
    public static final By a5_1Factor = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='A5.1 GWP KgCO2e']]//input[@type='text']");
    public static final By a5_2Factor = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='A5.2 GWP KgCO2e']]//input[@type='text']");
    public static final By a5_3Factor = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='A5.3 GWP KgCO2e']]//input[@type='text']");
    public static final By a5_4Factor = By.xpath(
            "//div[contains(@class,'dx-texteditor')][.//span[text()='A5.4 GWP KgCO2e']]//input[@type='text']");
    // two different buttons carry aria-label='Save': the page toolbar one (a disk icon, and
    // disabled until the grid has unsaved changes) and the popup's green one. An unscoped
    // //div[@role='button'][@aria-label='Save'] returns the toolbar one first, so every save
    // click landed on a DISABLED button and nothing was ever saved - while the test still
    // passed, because the popup stayed open holding the values that had just been typed
    public static final By POPUP_SAVE_BUTTON = By.xpath(
            "//div[contains(@class,'dx-overlay-content')]//div[@role='button'][@aria-label='Save']");
    public static final By PSL_PAGE_SAVE_BUTTON = By.xpath(
            "//div[@role='button'][@aria-label='Save'][contains(@class,'toolbar-button')]");
    // the popup is gone once the EPD Code label is no longer on screen
    public static final By EPD_POPUP = By.xpath(
            "//div[contains(@class,'dx-overlay-content')]//span[text()='EPD Code']");
    // the grid draws a green border round a cell the popup save has changed, and marks it
    // dx-cell-modified. the mark lasts until the page save commits the change
    public static final By MODIFIED_CELL = By.xpath("//td[contains(@class,'dx-cell-modified')]");
    public static final By CLOSE_BUTTON = By.xpath("//div[contains(@class,'dx-closebutton')]/div");
    // Admin -> Dynamic Carbon Library. the menu is a flyout panel, not a dx menu, so its
    // entries are plain text rather than role='menuitem'
    public static final By ADMIN_MENU = By.xpath("//div[@role='button' and @aria-label='Admin']");
    public static final By DYNAMIC_CARBON_LIBRARY = By.xpath("//*[normalize-space(text())='Dynamic Carbon Library']");
    public static final By UNASSURED_TAB = By.xpath("//div[@role='button' and @aria-label='Unassured']");
    public static final By LIBRARY_SEARCH = By.xpath("//input[@placeholder='Search']");
    public static final By LIBRARY_ROW = By.xpath("//tr[contains(@class,'dx-data-row')]");
    // the confirm dialog shown by the page Save - scoped to the overlay so the page behind
    // it cannot provide a stray "Yes"
    public static final By CONFIRM_YES = By.xpath(
            "//div[contains(@class,'dx-overlay-content')]//div[@role='button'][normalize-space()='Yes']");

    // the library grid has 26 columns and most headers carry no text, only an aria-label, so
    // these two are read by position. the header row starts with a blank column that the data
    // rows do not have, so a data cell sits one to the left of its header: Created Date is
    // header 13 but cell 12, A5.2 is header 20 but cell 19
    private static final int CREATED_DATE_COLUMN = 12;
    private static final int A1A3_COLUMN = 14;
    private static final int A4_COLUMN = 17;
    private static final int A5_1_COLUMN = 18;
    private static final int A5_2_COLUMN = 19;
    private static final String DATE_TIME_FORMAT = "dd/MM/yyyy HH:mm";

    // the values this scenario writes, kept in one place so the update and the
    // verification can never drift apart
    public static final String NEW_EPD_CODE = "Test";
    public static final String NEW_EPD_DESCRIPTION = "Test123";
    // the app renders and accepts dates as dd/MM/yyyy
    public static final String NEW_ISSUE_DATE = "15/12/2026";
    public static final String NEW_EXPIRY_DATE = "25/12/2026";
    public static final String NEW_A1A3 = "10";
    public static final String NEW_A4 = "20";
    public static final String NEW_A5_1 = "30";
    public static final String NEW_A5_2 = "20";
    public static final String NEW_A5_3 = "18";
    public static final String NEW_A5_4 = "22";

    public void searchAndNavigateToRevisions() throws InterruptedException {
        waits.waitForVisible(ESTIMATES);
        click(ESTIMATES);
        System.out.println("Clicked on Estimates");
        Thread.sleep(3000);

        waits.waitForClickable(SEARCH);
        WebElement search = find(SEARCH);
        search.click();
        // the box keeps the previous search, so typing alone would append to it
        search.clear();
        search.sendKeys(PROJECT_NO);
        System.out.println("Searched for " + PROJECT_NO);
        Thread.sleep(3000);

        // wait for the filtered row - the grid is virtualised, so the row does not exist
        // in the DOM until the search has narrowed it down
        waits.waitForVisible(PROJECT_ROW);
        new Actions(driver).contextClick(find(PROJECT_ROW)).perform();
        System.out.println("Right clicked on project");

        waits.waitForClickable(MANAGE_REVISIONS);
        click(MANAGE_REVISIONS);
        System.out.println("Clicked on Manage Revisions");
        Thread.sleep(3000);
    }

    public void navigateToPSLSection() throws InterruptedException {
        waits.waitForClickable(PSL_SECTION_TAB);
        click(PSL_SECTION_TAB);
        System.out.println("Clicked on Project-Specific Library dropdown");
        Thread.sleep(1000);
    }

    public void clickViewUpdateButton() throws InterruptedException {
        waits.waitForClickable(VIEW_UPDATE_BUTTON);
        click(VIEW_UPDATE_BUTTON);
        System.out.println("Clicked on View/Update button");
        Thread.sleep(2000);
    }

    // Clear the box, then type. BasePage.enterText calls element.clear(), which a DevExtreme
    // editor ignores, and the number box swallows Ctrl+A as well - both left the cursor at the
    // end, so 25 typed into a box already holding 10 came out as 1025. Backspacing from the
    // end is the only clear the widget honours, and TAB is what commits the value to Angular.
    private void setValue(By locator, String value) throws InterruptedException {
        WebElement field = find(locator);
        commonUtils.scrollToElement(field);
        field.click();
        Thread.sleep(500);

        field.sendKeys(Keys.END);
        for (int i = 0; i < 20; i++)
            field.sendKeys(Keys.BACK_SPACE);

        field.sendKeys(value);
        field.sendKeys(Keys.TAB);
        Thread.sleep(1000);

        // fail here rather than letting a half-cleared box be saved. a GWP box re-renders 18
        // as 18.0000, so a value followed by decimals is still the value that was asked for
        String actual = valueOf(locator);
        if (!actual.equals(value) && !actual.startsWith(value + "."))
            throw new RuntimeException("Could not set '" + value + "' - the box reads [" + actual + "]");
    }

    public void updateEPDDetails() throws InterruptedException {
        waits.waitForClickable(EPDCode);
        setValue(EPDCode, NEW_EPD_CODE);
        setValue(EPDDescription, NEW_EPD_DESCRIPTION);
        System.out.println("Entered EPD Code and Description");

        // expiry first. the app refuses an issue date later than the expiry date and marks the
        // box dx-invalid, which silently reverts on save - setting issue while the old expiry
        // (06/02/2026) was still in place was what lost the new issue date every run
        setValue(expiryDateInput, NEW_EXPIRY_DATE);
        setValue(issueDateInput, NEW_ISSUE_DATE);
        System.out.println("Entered Expiry and Issue dates");

        // straight into the GWP boxes - the "Available?" dropdowns beside them are not touched
        changedFactors.clear();
        setFactor("A1-A3", a1A3Factor, NEW_A1A3);
        setFactor("A4", a4Factor, NEW_A4);
        setFactor("A5.1", a5_1Factor, NEW_A5_1);
        setFactor("A5.2", a5_2Factor, NEW_A5_2);
        setFactor("A5.3", a5_3Factor, NEW_A5_3);
        setFactor("A5.4", a5_4Factor, NEW_A5_4);

        System.out.println("Entered the carbon factors. Changed by this run: "
                + (changedFactors.isEmpty() ? "none - every box already held the value" : changedFactors));
    }

    // write one A module value, and remember it when it is actually a change. only a value the
    // app had to change gets a green border in the grid, so this is the list the highlight
    // check is allowed to expect
    private void setFactor(String name, By locator, String value) throws InterruptedException {
        boolean changed = !sameNumber(valueOf(locator), value);
        setValue(locator, value);
        if (changed)
            changedFactors.add(name + " = " + value);
    }

    public void clickPopupSaveButton() throws InterruptedException {
        waits.waitForClickable(POPUP_SAVE_BUTTON);
        click(POPUP_SAVE_BUTTON);
        System.out.println("Clicked Save button in popup");

        // the popup closing is the proof that the save was taken. without this the run
        // carried on against a popup that was still open and read back its own typed values
        waits.waitForInvisibility(EPD_POPUP);
        System.out.println("Popup closed");
        Thread.sleep(2000);
    }

    // the A module values this run actually changed, as "A4 = 20". a box that already held the
    // value is not in here, because the app marks nothing for it
    private List<String> changedFactors = new ArrayList<String>();

    // true once the page save has actually committed. only then does the app create a new
    // Unassured entry, so only then can its Created Date be today's
    private boolean savedThisRun = false;

    // the grid holds numbers as 11.0000, so compare them as numbers rather than as text
    private boolean sameNumber(String a, String b) {
        try {
            return Double.parseDouble(a) == Double.parseDouble(b);
        } catch (NumberFormatException e) {
            // a blank box, or a grid cell showing "--" - not the number being looked for
            return false;
        }
    }

    // after the popup save the grid puts a green border on each cell it has changed and marks
    // it dx-cell-modified. every A module value this run changed has to be among them
    public void verifyUpdatedValuesHighlighted() {
        // a run that writes the values already stored changes nothing, so the app marks no
        // cell. there is no highlight to look for, and that is not a failure
        if (changedFactors.isEmpty()) {
            System.out.println("No A module value changed this run - the grid has nothing to highlight");
            return;
        }

        waits.waitForVisible(MODIFIED_CELL);

        List<String> highlighted = new ArrayList<String>();
        for (WebElement cell : driver.findElements(MODIFIED_CELL))
            highlighted.add(cell.getText().trim());

        System.out.println("Changed this run: " + changedFactors);
        System.out.println("Highlighted cells: " + highlighted);

        // check each changed value separately so a failure names the module that is missing
        // rather than just saying the set did not match
        for (String factor : changedFactors) {
            String value = factor.substring(factor.indexOf('=') + 1).trim();

            boolean found = false;
            for (String text : highlighted)
                if (sameNumber(text, value))
                    found = true;

            Assert.assertTrue("The " + factor + " cell was not highlighted - highlighted cells were " + highlighted,
                    found);
        }

        System.out.println("Verified every changed A module value is highlighted");
    }

    private String valueOf(By locator) {
        String value = find(locator).getAttribute("value");
        return value == null ? "" : value.trim();
    }

    public void clickSaveButtonInPSLPage() throws InterruptedException {
        // the toolbar Save stays dx-state-disabled until the grid has something to commit.
        // Selenium reports a disabled div as clickable, so the class has to be checked by hand
        boolean enabled = false;
        for (int i = 0; i < 20; i++) {
            if (!find(PSL_PAGE_SAVE_BUTTON).getAttribute("class").contains("dx-state-disabled")) {
                enabled = true;
                break;
            }
            Thread.sleep(1000);
        }

        // it stays disabled when the popup save had nothing to commit - which is the case on
        // any run after the first, because the values written are the ones already stored.
        // there is nothing to save, so skip the click rather than clicking a dead button
        if (!enabled) {
            System.out.println("Save is still disabled - the grid has no changes to commit, skipping");
            return;
        }
        // from here the save really does commit, so this run creates a new Unassured entry
        savedThisRun = true;

        click(PSL_PAGE_SAVE_BUTTON);
        System.out.println("Clicked Save button in PSL page");

        // "Saving these changes will create a new Unassured entry in the Dynamic Library.
        // Do you want to continue?" - the save does not go through until this is answered.
        // give it time to appear rather than looking once after a fixed sleep: missing it
        // would leave the changes uncommitted while the run carried on
        for (int i = 0; i < 15; i++) {
            if (!driver.findElements(CONFIRM_YES).isEmpty())
                break;
            Thread.sleep(1000);
        }

        if (!driver.findElements(CONFIRM_YES).isEmpty()) {
            click(CONFIRM_YES);
            System.out.println("Clicked Yes on confirmation dialog");
            waits.waitForInvisibility(CONFIRM_YES);
        } else {
            System.out.println("No confirmation dialog appeared");
        }

        Thread.sleep(3000);
    }

    // reopen the popup from scratch and read what the server gave back. this is the only
    // check that proves the values were stored rather than still sitting in the browser
    public void verifyUpdatedEPDDetailsInPopup() throws InterruptedException {
        waits.waitForClickable(VIEW_UPDATE_BUTTON);
        click(VIEW_UPDATE_BUTTON);
        waits.waitForVisible(EPD_POPUP);
        System.out.println("Reopened View/Update popup");
        Thread.sleep(2000);

        Assert.assertEquals("EPD Code mismatch", NEW_EPD_CODE, valueOf(EPDCode));
        Assert.assertEquals("EPD Description mismatch", NEW_EPD_DESCRIPTION, valueOf(EPDDescription));
        Assert.assertEquals("Issue Date mismatch", NEW_ISSUE_DATE, valueOf(issueDateInput));
        Assert.assertEquals("Expiry Date mismatch", NEW_EXPIRY_DATE, valueOf(expiryDateInput));
        Assert.assertEquals("A1-A3 GWP mismatch", NEW_A1A3, valueOf(a1A3Factor));
        Assert.assertEquals("A4 GWP mismatch", NEW_A4, valueOf(a4Factor));
        Assert.assertTrue("A5.2 GWP mismatch - expected " + NEW_A5_2 + " but the box reads " + valueOf(a5_2Factor),
                sameNumber(valueOf(a5_2Factor), NEW_A5_2));
        System.out.println("Verified updated EPD details in popup");
    }

    public void openDynamicCarbonLibrary() throws InterruptedException {
        waits.waitForClickable(ADMIN_MENU);
        click(ADMIN_MENU);
        System.out.println("Clicked on Admin dropdown");
        Thread.sleep(2000);

        waits.waitForClickable(DYNAMIC_CARBON_LIBRARY);
        click(DYNAMIC_CARBON_LIBRARY);
        System.out.println("Clicked on Dynamic Carbon Library");
        Thread.sleep(6000);

        // Unassured is the tab the new entry lands in. it opens selected, but click it so the
        // test does not depend on that staying true
        waits.waitForClickable(UNASSURED_TAB);
        click(UNASSURED_TAB);
        System.out.println("Opened the Unassured tab");
        Thread.sleep(3000);
    }

    public void searchResourceInDynamicCarbonLibrary() throws InterruptedException {
        waits.waitForClickable(LIBRARY_SEARCH);
        WebElement search = find(LIBRARY_SEARCH);
        search.click();
        search.clear();
        search.sendKeys(PSL_RESOURCE);
        System.out.println("Searched the library for " + PSL_RESOURCE);
        Thread.sleep(6000);
    }

    // the newest Unassured entry for this resource is the one this run created. check it
    // carries the A5.2 value that was written, and that it was created today
    public void verifyUpdatedValueInDynamicCarbonLibrary() throws InterruptedException {
        waits.waitForVisible(LIBRARY_ROW);

        Date newest = null;
        String newestDate = "";
        // the scroll passes see the same rows more than once, so count them by their created
        // date rather than counting every sighting
        java.util.Set<String> matches = new java.util.HashSet<String>();

        // the grid is virtualised and holds dozens of entries for this resource, so only a
        // dozen rows exist in the DOM at a time. walk it down a screen at a time and look at
        // every row on the way rather than only the ones that happen to be rendered now
        for (int screen = 0; screen < 14; screen++) {

            for (WebElement row : driver.findElements(LIBRARY_ROW)) {
                try {
                    List<WebElement> cells = row.findElements(By.tagName("td"));
                    // the spare rows at the bottom of a virtualised grid are empty placeholders
                    if (cells.size() <= A5_2_COLUMN)
                        continue;

                    String created = cells.get(CREATED_DATE_COLUMN).getText().trim();
                    Date when = parseDateTime(created);
                    if (when == null || !isOurEntry(cells))
                        continue;

                    matches.add(created);
                    if (newest == null || when.after(newest)) {
                        newest = when;
                        newestDate = created;
                    }
                } catch (StaleElementReferenceException e) {
                    // the grid recycles its row elements as it redraws, so a row found a moment
                    // ago can be gone by the time its cells are read. the row itself is still in
                    // the grid - skip it here and the next pass down picks it up again
                    continue;
                }
            }

            scrollLibraryDown();
        }

        Assert.assertNotNull("No " + PSL_RESOURCE + " entry carrying the values this test wrote (A1-A3 " + NEW_A1A3
                + ", A4 " + NEW_A4 + ", A5.1 " + NEW_A5_1 + ", A5.2 " + NEW_A5_2
                + ") was found in the Unassured tab", newest);
        System.out.println("Found " + matches.size() + " matching Unassured entries, newest created " + newestDate);

        // only a run that actually committed creates an entry. when the save was skipped the
        // newest match is an earlier run's, and its date says nothing about this one
        if (savedThisRun) {
            String today = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
            Assert.assertTrue("The newest matching Unassured entry was created " + newestDate + " - expected today, "
                    + today, newestDate.startsWith(today));
            System.out.println("Verified the updated value reached the Dynamic Carbon Library today");
        } else {
            System.out.println("Nothing was saved this run, so no entry was created now - "
                    + "the updated value is present from an earlier run, created " + newestDate);
        }
    }

    // the Unassured tab is shared UAT data and other testers add entries for this resource all
    // the time - the newest row overall is often somebody else's. a row is this test's only if
    // it carries every carbon value the popup wrote
    private boolean isOurEntry(List<WebElement> cells) {
        return sameNumber(cells.get(A1A3_COLUMN).getText().trim(), NEW_A1A3)
                && sameNumber(cells.get(A4_COLUMN).getText().trim(), NEW_A4)
                && sameNumber(cells.get(A5_1_COLUMN).getText().trim(), NEW_A5_1)
                && sameNumber(cells.get(A5_2_COLUMN).getText().trim(), NEW_A5_2);
    }

    private void scrollLibraryDown() throws InterruptedException {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "var c=document.querySelector('.dx-datagrid-rowsview .dx-scrollable-container');"
                        + "if(c) c.scrollTop = c.scrollTop + c.clientHeight*0.8;");
        Thread.sleep(1200);
    }

    // the grid shows dd/MM/yyyy HH:mm. anything else is a cell this check cannot use
    private Date parseDateTime(String text) {
        try {
            return new SimpleDateFormat(DATE_TIME_FORMAT).parse(text);
        } catch (java.text.ParseException e) {
            return null;
        }
    }

    // the green 'i' in the resource's first column. the app draws it only when a carbon factor
    // for this resource exists in the Contractor's Dynamic Carbon Library, so its presence is
    // the page's own statement that the resource made it into the library
    public void verifyResourceAddedToDynamicLibrary() throws InterruptedException {
        Thread.sleep(2000);

        List<WebElement> icons = driver.findElements(RESOURCE_INFO_ICON);

        if (icons.isEmpty()) {
            System.out.println(PSL_RESOURCE + " has no info icon - it was NOT added to the Dynamic Carbon Library");
        } else {
            // the tooltip says which library and which kind of factor it found
            System.out.println(PSL_RESOURCE + " shows the info icon - " + icons.get(0).getAttribute("title"));
        }

        Assert.assertFalse("The green info icon is missing for " + PSL_RESOURCE
                + " - the resource was not added to the Dynamic Carbon Library", icons.isEmpty());
    }

    public void clickCloseButton() throws InterruptedException {
        waits.waitForClickable(CLOSE_BUTTON);
        click(CLOSE_BUTTON);
        System.out.println("Clicked Close button");
        Thread.sleep(1000);
    }
}
