package com.vtiger.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class WindowTabsHandle {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:100/");
        driver.manage().window().maximize();

        driver.findElement(By.linkText("vtiger Customer Portal")).click();

        Thread.sleep(3000);

       Set<String> set= driver.getWindowHandles();
        Iterator<String> it=set.iterator();

        String pwin=it.next();
        String cwin=it.next();
        System.out.println(pwin);
        System.out.println(cwin);

        driver.switchTo().window(cwin);
        driver.findElement(By.xpath("//span[contains(text(),'Login')]")).click();

        driver.switchTo().window(pwin);
        driver.findElement(By.name("user_name")).sendKeys("Swati");





    }
}
