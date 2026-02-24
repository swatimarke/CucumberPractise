package com.vtiger.Pages;

import com.vtiger.stepsdefinitions.basesteps;
import com.vtiger.utilities.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends CommonMethods {

    private WebDriver driver;
    public LoginPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);


    }



    @FindBy(xpath="//input[@name='user_name']")
    WebElement tb_userid;

    @FindBy (how= How.XPATH,using="//input[@name='user_password']")
    WebElement tb_pwd;

    @FindBy (xpath="//input[@name='Login']")
    WebElement btn_login;

    @FindBy (xpath="//img[@src='include/images/vtiger-crm.gif']")
    WebElement img_logo;

    @FindBy (xpath="//td[contains(text(),'You must specify a valid username and password. ')]")
    WebElement msg_error;
    public void login(String uid,String pwd)
    {
        setusername(uid);
        setpassword(pwd);
        basesteps.logger.info("Screenshot of login page"+ getScreenshot());
        clickLogin();

    }


    public void setusername(String uid)
    {
//        tb_userid.clear();
//       tb_userid.sendKeys(uid);
       setinput(tb_userid,uid,uid+"has been entered into Username field");

        //(tb_userid,uid,uid+"has been entered into username field");
    }

    public void setpassword(String pwd)
    {
//       tb_pwd.clear();
//        tb_pwd.sendKeys(pwd);
        setinput(tb_pwd,pwd,pwd+"has been entered into Password field");
        //setInput(tb_pwd,pwd,pwd+"has been entered into password field");
    }
    public void clickLogin()
    {
   //btn_login.click();
        clickElement(btn_login,"Login button clicked");
        //clickElement(btn_login,"Login button clicked");
    }
    public void verifyUserName()
    {
         //tb_userid.isDisplayed();
        ElementDisplay(tb_userid,"Username field is displaying");
        //ElementDisplay(tb_userid,"Username field is verified");
    }



    public void verifyLogo()
    {
       // img_logo.isDisplayed();
        ElementDisplay(img_logo,"Logo is present");
        //ElementDisplay(img_logo,"Logo is present");
    }



    public void verifyErrorMsg()
    {
         //msg_error.isDisplayed();
         ElementDisplay(msg_error,"Error message validated successfully");
        //ElementDisplay(msg_error,"Error message validated successfully");
    }




}
