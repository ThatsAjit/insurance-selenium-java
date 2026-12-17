package com.tricentis.bdd.steps;

import com.tricentis.bdd.context.ScenarioContext;
import com.tricentis.pages.QuotePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/** The home page, the truck / motorcycle / camper variants of the form, stepping back and the price table. */
public class VehicleTypeSteps {
    private final ScenarioContext ctx;

    public VehicleTypeSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @Given("I open the insurance home page")
    public void iOpenTheInsuranceHomePage() {
        ctx.setQuote(new QuotePage(ctx.driver()).openHome());
    }

    @Given("I open the {string} insurance form")
    public void iOpenTheInsuranceForm(String vehicleType) {
        ctx.setQuote(new QuotePage(ctx.driver()).openForm(vehicleType));
    }

    @When("I go back to the previous step")
    public void iGoBackToThePreviousStep() {
        ctx.quote().prev();
    }

    @Then("the navigation offers:")
    public void theNavigationOffers(List<String> expected) {
        List<String> links = ctx.quote().navigationLinks();
        for (String link : expected) {
            assertTrue(links.contains(link), link + " in " + links);
        }
    }

    @Then("the form title is {string}")
    public void theFormTitleIs(String title) {
        assertEquals(ctx.quote().formTitle(), title, "Form title");
    }

    @Then("the vehicle step shows the fields:")
    public void theVehicleStepShowsTheFields(List<String> fields) {
        for (String field : fields) {
            assertTrue(ctx.quote().isFieldShown(field), "Field shown: " + field);
        }
    }

    @Then("the vehicle step hides the fields:")
    public void theVehicleStepHidesTheFields(List<String> fields) {
        for (String field : fields) {
            assertFalse(ctx.quote().isFieldShown(field), "Field hidden: " + field);
        }
    }

    @Then("the {string} field has the value {string}")
    public void theFieldHasTheValue(String field, String value) {
        assertEquals(ctx.quote().fieldValue(field), value, "Value of " + field);
    }

    @Then("the price table row {string} reads:")
    public void thePriceTableRowReads(String label, List<String> expected) {
        assertEquals(ctx.quote().priceTableRow(label), expected, "Row " + label);
    }
}
