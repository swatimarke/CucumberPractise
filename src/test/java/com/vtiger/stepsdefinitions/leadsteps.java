package com.vtiger.stepsdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import java.util.List;
import java.util.Map;

public class leadsteps extends basesteps {

    @When("user click on new lead link")
    public void user_click_on_new_lead_link() {

        //driver.findElement(By.linkText("New Lead")).click();
        hp.clickNewLead();
    }
    @When("user enters lastname and company and click on save button")
    public void user_enters_lastname_and_company_and_click_on_save_button() {

//        driver.findElement(By.name("lastname")).sendKeys("Modi");
//        driver.findElement(By.name("company")).sendKeys("BJP");
//        driver.findElement(By.name("button")).click();
        //ldp.createlead("Modi","BJP");
        ldp.createlead(dt.get(ScenarioName).get("FirstName"),dt.get(ScenarioName).get("LastName"),dt.get(ScenarioName).get("Company"));


    }
    @Then("lead should be created successfully")
    public void lead_should_be_created_successfully() {
        //driver.findElement(By.xpath("//td[text()='Last Name:']/following::td[1]")).getText().equals("Modi");
        //driver.findElement(By.xpath("//td[text()='Company:']/following::td[1]")).getText().equals("BJP");
        ldp.verifyLastNameText(dt.get(ScenarioName).get("LastName"));
        ldp.verifyCompanyText(dt.get(ScenarioName).get("Company"));

    }


    @When("click on new lead and fill mandatory info and save and validate lead creation")
    public void click_on_new_lead_and_fill_mandatory_info_and_save_and_validate_lead_creation(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> lst = dataTable.asMaps();
        for(Map<String,String>m:lst)
        {

            //driver.findElement(By.linkText("New Lead")).click();
            hp.clickNewLead();
//            driver.findElement(By.name("lastname")).sendKeys(m.get("lastname"));
//            driver.findElement(By.name("company")).sendKeys(m.get("company"));
//            driver.findElement(By.name("button")).click();
            ldp.createlead("Mr",m.get("lastname"),m.get("company"));
//            driver.findElement(By.xpath("//td[text()='Last Name:']/following::td[1]")).getText().equals(m.get("lastname"));
//            driver.findElement(By.xpath("//td[text()='Company:']/following::td[1]")).getText().equals(m.get("company"));
            ldp.verifyLastNameText(m.get("lastname"));
            ldp.verifyCompanyText(m.get("company"));


        }
    }

    @When("click on logout and close the browser")
    public void click_on_logout_and_close_the_browser() {
    //driver.findElement(By.linkText("Logout")).click();
        hp.clickLogout();
    driver.quit();

    }







}
