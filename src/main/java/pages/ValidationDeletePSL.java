package pages;

import common.BasePage;
import common.WaitUtils;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ValidationDeletePSL extends BasePage {

    public ValidationDeletePSL(WebDriver driver) {
        super(driver);
    }

    protected WaitUtils waits = new WaitUtils(driver);


    public static final String PROJECT_NO = "102286.01";

    public static final By ESTIMATES = By.xpath("//div[@role='button' and @aria-label='Estimates']");
    public static final By PROJECT_ROW = By.xpath("//tr[contains(@class,'dx-data-row')]//td[not(contains(@class,'dx-hidden-cell'))]//span[text()='" + PROJECT_NO + "']");
    public static final By SEARCH = By.xpath("//input[@placeholder='Search']");
    public static final By MANAGE_REVISIONS = By.xpath("//span[normalize-space()='Manage Revisions']");
    public static final By LOADING_OVERLAY = By.xpath("//div[contains(@class, 'dx-loadpanel-content')]");
    public static final By PSL_SECTION_TAB = By.xpath("//div[@role='menuitem']//span[normalize-space()='Project-Specific Library']");
    public static final By USE_EXISTING_OPTION = By.xpath(
            "//div[contains(@class,'dx-menu-item-content')][normalize-space()='Use existing from another baseline']"
          + " | //div[contains(@class,'dx-item-content')][normalize-space()='Use existing from another baseline']"
          + " | //span[contains(@class,'dx-menu-item-text')][normalize-space()='Use existing from another baseline']");
    public static final By VIEW_PSL_OPTION = By.xpath("//span[contains(@class,'dx-menu-item-text')][normalize-space()='View Project-Specific Library']");
    public static final By DELETE_PSL_OPTION = By.xpath("//span[contains(@class,'dx-menu-item-text')][normalize-space()='Delete Project-Specific Library']");
    // the baseline picked from the "Use existing from another baseline" popup
    public static final String BASELINE_NO = "101945.01";

    // the popup has its own Search box, and its grid is virtualised - the row does not
    // exist in the DOM until it has been searched for, which is why waiting timed out
    public static final By POPUP_SEARCH = By.xpath(
            "//div[contains(@class,'dx-overlay-content')]//input[@placeholder='Search']");
    public static final By POPUP_ESTIMATE_ROW = By.xpath(
            "//div[contains(@class,'dx-overlay-content')]//tr[contains(@class,'dx-data-row')]"
                    + "[.//span[text()='" + BASELINE_NO + "']]");
    // aria-label is "Save" with a capital S - the lowercase 'save' never matched anything.
    // the Save Layout button alongside it carries no aria-label at all, so there is no clash
    public static final By SAVE_BUTTON = By.xpath("//div[@role='button' and @aria-label='Save']");
    // the confirmation dialog shown by Delete - scoped to the overlay so the page behind
    // it cannot provide a stray "Yes"
    public static final By DELETE_CONFIRM_YES = By.xpath(
            "//div[contains(@class,'dx-overlay-content')]//div[@role='button'][normalize-space()='Yes']");
    // the toast shown after the delete - the app reports success, not a refusal
    public static final By TOAST_MESSAGE = By.xpath("//div[contains(@class,'dx-toast-message')]");

    public void waitForLoadingToFinish() {
        try {
            waits.waitForInvisibility(LOADING_OVERLAY);
        } catch (Exception e) {
            // Overlay may not appear or vanish too quickly
        }
    }

    // no try/catch here on purpose: printing a failure and carrying on left the run to die
    // several steps later with an unrelated error
    public void searchAndNavigateToRevisions() throws InterruptedException {
        waitForLoadingToFinish();
        waits.waitForVisible(ESTIMATES);
        click(ESTIMATES);
        System.out.println("Clicked on Estimates");
        waitForLoadingToFinish();
        Thread.sleep(3000);

        waits.waitForClickable(SEARCH);
        WebElement search = find(SEARCH);
        search.click();
        // the box keeps the previous search, so typing alone would append to it
        search.clear();
        search.sendKeys(PROJECT_NO);
        System.out.println("Searched for " + PROJECT_NO);
        Thread.sleep(3000);

        // wait for the filtered row instead of grabbing it straight away - findElement
        // here threw before the grid had re-rendered
        waits.waitForVisible(PROJECT_ROW);
        new Actions(driver).contextClick(find(PROJECT_ROW)).perform();
        System.out.println("Right clicked on project");

        waits.waitForClickable(MANAGE_REVISIONS);
        click(MANAGE_REVISIONS);
        System.out.println("Clicked on Manage Revisions");
        waitForLoadingToFinish();
    }

    public void navigateToPSLSection() throws InterruptedException {
        waits.waitForClickable(PSL_SECTION_TAB);
        click(PSL_SECTION_TAB);
        System.out.println("Clicked on Project-Specific Library dropdown");
        Thread.sleep(1000);
    }

    // a library that has already been attached cannot be attached again, and the menu drops
    // the option altogether - so a second run of this scenario would fail at this step even
    // though there is nothing wrong. when that happens the setup is simply already done
    private boolean libraryAlreadyAttached = false;

    // what the toast said, captured while it was still on screen
    private String lastToastMessage = "";

    public void selectUseExistingOption() throws InterruptedException {
        if (driver.findElements(USE_EXISTING_OPTION).isEmpty()) {
            libraryAlreadyAttached = true;
            System.out.println("The library is already attached - skipping the setup steps");
            return;
        }

        click(USE_EXISTING_OPTION);
        System.out.println("Clicked on Use existing from another baseline");
        waitForLoadingToFinish();
    }

    public void selectEstimateFromPopup() throws InterruptedException {
        if (libraryAlreadyAttached)
            return;

        Thread.sleep(3000);

        // filter the popup down to the baseline first - the grid only renders the rows
        // that are on screen, so an unfiltered grid simply does not contain this one
        waits.waitForClickable(POPUP_SEARCH);
        WebElement search = find(POPUP_SEARCH);
        search.click();
        search.clear();
        search.sendKeys(BASELINE_NO);
        System.out.println("Searched the popup for " + BASELINE_NO);
        Thread.sleep(3000);

        waits.waitForVisible(POPUP_ESTIMATE_ROW);
        click(POPUP_ESTIMATE_ROW);
        System.out.println("Selected estimate " + BASELINE_NO + " from popup");
        Thread.sleep(1000);
    }

    public void clickSave() throws InterruptedException {
        if (libraryAlreadyAttached)
            return;

        waits.waitForClickable(SAVE_BUTTON);
        click(SAVE_BUTTON);
        System.out.println("Clicked on Save");
        waitForLoadingToFinish();
        Thread.sleep(3000);
    }

    public void viewProjectSpecificLibrary() throws InterruptedException {
        waits.waitForClickable(PSL_SECTION_TAB);
        click(PSL_SECTION_TAB);
        System.out.println("Clicked on Project-Specific Library dropdown again");
        waits.waitForVisible(VIEW_PSL_OPTION);
        click(VIEW_PSL_OPTION);
        System.out.println("Clicked on View Project-Specific Library");
        waitForLoadingToFinish();
        Thread.sleep(3000);
    }

    public void navigateBackToEstimateRevisions() throws InterruptedException {
        driver.navigate().back();
        System.out.println("Navigated back to Estimate Revisions Management page");
        waitForLoadingToFinish();
        Thread.sleep(3000);
    }

    public void clickDeleteProjectSpecificLibraryOption() throws InterruptedException {
        waits.waitForVisible(DELETE_PSL_OPTION);
        click(DELETE_PSL_OPTION);
        System.out.println("Clicked on Delete Project-Specific Library");

        waits.waitForClickable(DELETE_CONFIRM_YES);
        click(DELETE_CONFIRM_YES);
        System.out.println("Confirmed the delete");

        // the toast fades after a few seconds, so it has to be read here - by the time the
        // next step runs there is nothing left on the page to look at
        waits.waitForVisible(TOAST_MESSAGE);
        lastToastMessage = find(TOAST_MESSAGE).getText().trim();
        System.out.println("Message displayed: " + lastToastMessage);

        waitForLoadingToFinish();
    }

    public void verifyToastMessage(String expectedMessage) {
        Assert.assertEquals("Message mismatch", expectedMessage, lastToastMessage);
        System.out.println("Verified the message");
    }
}
