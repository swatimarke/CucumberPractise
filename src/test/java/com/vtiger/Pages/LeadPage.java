package com.vtiger.Pages;

import com.vtiger.stepsdefinitions.basesteps;
import com.vtiger.utilities.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LeadPage extends CommonMethods {

    private WebDriver driver;
    public LeadPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);


    }

    @FindBy(xpath="//input[@name='firstname']")
    WebElement tb_firstname;

    @FindBy(xpath="//input[@name='lastname']")
    WebElement tb_lastname;

    @FindBy (how= How.XPATH,using="//input[@name='company']")
    WebElement tb_company;

    @FindBy (xpath="//input[@name='button']")
    WebElement btn_save;

    @FindBy(xpath ="//td[text()='Last Name:']/following::td[1]")
     WebElement txt_lastname_value;

    @FindBy(xpath ="//td[text()='Company:']/following::td[1]")
    WebElement txt_company_value;



    public void createlead(String fname,String lname,String comp)
    {
        setFirstname(fname);
        setLastname(lname);
        setCompany(comp);
        basesteps.logger.info("Screenshot of lead page"+ getScreenshot());
        clickSave();

    }


    public void setFirstname(String fname)
    {
//       tb_firstname.clear();
//        tb_firstname.sendKeys(fname);
        setinput(tb_firstname,fname,fname+" entered into firstname field");

        //setInput(tb_firstname,fname,fname+"entered into firstname field");
    }


    public void setLastname(String lname)

    {
        //tb_lastname.clear();
       //tb_lastname.sendKeys(lname);
       setinput(tb_lastname,lname,lname+" entered into lastname field");

        //setInput(tb_lastname,lname,lname+"entered into lastname field");
    }
    public void setCompany(String comp)
    {
//       tb_company.clear();
//       tb_company.sendKeys(comp);
       setinput(tb_company,comp,comp+" entered into company field");
        //setInput(tb_company,comp,comp+"entered into company field");

    }
    public void clickSave()
    {
        //btn_save.click();
        clickElement(btn_save,"save button clicked");
        //clickElement(btn_save,"save button clicked");
    }
    public void verifyLastNameText(String lname)
    {
        //txt_lastname_value.getText().equals(lname);
        verifyGetText(txt_lastname_value,lname,"Lastname text validated");
        //verifyGetText(txt_lastname_val,lname,"Lastname text validated");
    }
    public void verifyCompanyText(String comp)
    {
        //txt_company_value.getText().equals(comp);
        verifyGetText(txt_company_value,comp,"Companytext validated");

        // verifyGetText(txt_company_val,comp,"Company text validated");
    }

}
