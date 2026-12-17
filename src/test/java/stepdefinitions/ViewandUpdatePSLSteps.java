package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.TestContext;

public class ViewandUpdatePSLSteps {

    private TestContext context = Hooks.getContext();

    // Add your step definitions here for ViewandUpdatePSL.feature

    @Then("User navigates to Estimate Revisions Management Page for View and Update")
    public void user_navigates_to_revisions_for_view_and_update() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().searchAndNavigateToRevisions();
    }

    @Then("User navigate to Project Specific Library section for View and Update")
    public void user_navigate_to_psl_section_for_view_and_update() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().navigateToPSLSection();
    }

    @Then("User clicks on View or Update button")
    public void user_clicks_on_view_update_button() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().clickViewUpdateButton();
    }

    @Then("User updates the EPD details in the popup")
    public void user_updates_the_epd_details_in_the_popup() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().updateEPDDetails();
    }

    @Then("User clicks on save button in the popup")
    public void user_clicks_on_save_button_in_the_popup() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().clickPopupSaveButton();
    }

    @Then("Updated EPD details should be highlighted in Project Specific Library")
    public void updated_epd_details_should_be_highlighted() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().verifyUpdatedValuesHighlighted();
    }

    @When("User clicks on save button in Project Specific Library Page")
    public void user_clicks_on_save_button_in_project_specific_library_page() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().clickSaveButtonInPSLPage();

    }

    @Then("User should verify the updated EPD details in the popup")
    public void user_should_verify_the_updated_epd_details_in_the_popup() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().verifyUpdatedEPDDetailsInPopup();
    }

    @Then("User clicks on close button")
    public void user_clicks_on_close_button() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().clickCloseButton();
    }
    @Then("User navigates to Dynamic Carbon Library")
    public void user_navigates_to_dynamic_carbon_library() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().openDynamicCarbonLibrary();
    }

    @Then("User searches the updated resource in Dynamic Carbon Library")
    public void user_searches_the_updated_resource_in_dynamic_carbon_library() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().searchResourceInDynamicCarbonLibrary();
    }

    @Then("User should verify the updated value in the Unassured tab")
    public void user_should_verify_the_updated_value_in_the_unassured_tab() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().verifyUpdatedValueInDynamicCarbonLibrary();
    }

    @Then("User should verify the resource is added in Dynamic Carbon Library")
    public void user_should_verify_the_resource_is_added_in_dynamic_carbon_library() throws InterruptedException {
        context.getPageManager().getViewandUpdatePSLPage().verifyResourceAddedToDynamicLibrary();
    }
}
