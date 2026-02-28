package com.vtiger.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class AutoitFileUpload_robot {

    public static void main(String[] args) throws InterruptedException, AWTException {


        WebDriver driver=new ChromeDriver();
        driver.get("http://localhost:100/");
        driver.manage().window().maximize();
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();
        driver.findElement(By.linkText("New Product")).click();

        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)","");
        Thread.sleep(2000);

        Actions act=new Actions(driver);
        act.click(driver.findElement(By.xpath("//input[@type='file']"))).build().perform();
        Thread.sleep(3000);
       // driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\dell\\OneDrive\\Desktop\\Hello.html");
         String file="C:\\Users\\dell\\OneDrive\\Desktop\\Hello.html";
        StringSelection stringSelection=new StringSelection(file);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection,null);
        Robot r =new Robot();
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_V);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.keyRelease(KeyEvent.VK_V);
        r.keyPress(KeyEvent.VK_ENTER);
        r.keyRelease(KeyEvent.VK_ENTER);


    }




}
