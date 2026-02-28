package com.vtiger.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AutoitFileUpload {

    public static void main(String[] args) throws InterruptedException {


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
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\dell\\OneDrive\\Desktop\\Hello.html");



    }




}
