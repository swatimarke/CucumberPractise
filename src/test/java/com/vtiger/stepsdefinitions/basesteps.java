package com.vtiger.stepsdefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import com.vtiger.Pages.HomePage;
import com.vtiger.Pages.LeadPage;
import com.vtiger.Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class basesteps {

    public static Map<String, Map<String, String>> dt ;

    public static Properties prop;
    public static String ScenarioName;
    public static WebDriver driver;
    public static LoginPage lp;
    public static HomePage hp;
    public static LeadPage ldp;
    public static  ExtentHtmlReporter htmlReporter;
    public static ExtentReports extent;
    public static ExtentTest logger;

    public void LaunchApp() throws Exception {



        //System.out.println(dt);
        //System.exit(0);

        if (prop.getProperty("browser").equalsIgnoreCase("headless")) {
            ChromeOptions options = new ChromeOptions();

            options.addArguments("--headless=new");
            driver = new ChromeDriver(options);
            //driver = new ChromeDriver();
        } else if ((prop.getProperty("browser").equalsIgnoreCase("firefox"))) {
            driver = new FirefoxDriver();

        } else if ((prop.getProperty("browser").equalsIgnoreCase("edge"))) {
            driver = new EdgeDriver();

        } else {
            driver = new ChromeDriver();
        }

        driver.get((prop.getProperty("Appurl")));
        driver.manage().window().maximize();
        int timeout = Integer.parseInt(prop.getProperty("globaltimeout"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));

        lp = new LoginPage(driver);
        hp = new HomePage(driver);
        ldp = new LeadPage(driver);


    }

    public void readsetting() throws Exception {
        prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/Config/setting.properties");
        prop.load(fis);

    }

    public void readdata() throws FilloException {
         dt = new HashMap<>();

        Fillo fillo = new Fillo();
        Connection connection = fillo.getConnection(System.getProperty("user.dir") + "/src/test/resources/TestData/data.xlsx");
        String strQuery = "Select * from Sheet1";
        Recordset recordset = connection.executeQuery(strQuery);
        List<String> ls = recordset.getFieldNames();

        while (recordset.next()) {
            Map<String, String> m = new HashMap<>();
            for(String colm: ls)
            {
                //System.out.println(recordset.getField("Scenario Name"));
                m.put(colm,recordset.getField(colm));
            }
            dt.put(recordset.getField("Scenario Name"),m);
        }


    }

    public void createExtentReport()
    {
        Date d=new Date();
        DateFormat ft=new SimpleDateFormat("ddMMyyyyhhmmss");
        String filename=ft.format(d);
        htmlReporter=new ExtentHtmlReporter(System.getProperty("user.dir")+"/src/test/java/com/vtiger/reports/ExtentReport_"+filename+".html");
        extent=new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setSystemInfo("Host Name","Automation Test Hub");
        extent.setSystemInfo("Enviornment","Test");
        extent.setSystemInfo("User Name","Swati S");
        htmlReporter.config().setDocumentTitle("Title");
        htmlReporter.config().setReportName("Name of the Report");
        htmlReporter.config().setTheme(Theme.STANDARD);



    }




}