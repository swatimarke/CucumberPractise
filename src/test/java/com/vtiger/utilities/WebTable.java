package com.vtiger.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:100/");
        driver.manage().window().maximize();
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();
        driver.findElement(By.linkText("Leads")).click();

        for(int i=5;i<25;i++)
        {
        String txt= driver.findElement(By.xpath("//table[@class='FormBorder']/tbody/tr["+i+"]/td[4]")).getText();
        if(txt.trim().equals("Susan Wilson"))
        {
            driver.findElements(By.linkText("edit")).get(i-5).click();
            break;

        }

        }

    }
}
