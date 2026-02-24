package com.vtiger.Pages;

import com.vtiger.utilities.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends CommonMethods {


    private WebDriver driver;
    public HomePage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);


    }


    @FindBy(linkText="Logout")
    WebElement lnk_logout;

    @FindBy(linkText="New Lead")
    WebElement lnk_newlead;

    @FindBy(linkText="Home")
    WebElement lnk_home;





    public void clickLogout()
    {
       // lnk_logout.click();
        clickElement(lnk_logout,"Link Logout clicked");
    }


    public void clickNewLead()
    {
        //lnk_newlead.click();
        clickElement(lnk_newlead,"Link New Lead clicked");
    }

    public void verifyhome()
    {
        //lnk_home.click();
        ElementDisplay(lnk_home,"Menu Home is displaying");
    }

    public void verifylogout()
    {
        //lnk_logout.isDisplayed();
        ElementDisplay(lnk_logout,"Link Logout exist");

    }


}
