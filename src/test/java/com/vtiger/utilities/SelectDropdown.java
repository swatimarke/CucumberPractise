package com.vtiger.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropdown {
    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/select-menu");

       WebElement dropdown= driver.findElement(By.xpath("//select[@id='cars']"));
       Select sel=new Select(dropdown);
       //check for multiple

        if(sel.isMultiple())
        {
            sel.selectByVisibleText("Saab");
            sel.selectByVisibleText("Opel");
            sel.selectByVisibleText("Audi");

            List<WebElement> selectedOptions=sel.getAllSelectedOptions();
            System.out.println("Selected Cars: ");
            for(WebElement option:selectedOptions)
            {
                System.out.println(option.getText());

            }
            sel.deselectAll();


        }
        driver.quit();

    }



}
