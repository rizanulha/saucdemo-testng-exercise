package com.qa.bootcamp.tests;

import com.qa.bootcamp.utils.ExcelUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class LoginTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void doLogin(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    // 1. Hard Assert
    @Test(priority = 1)
    public void testLoginHardAssert() {
        doLogin("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "URL tidak mengarah ke halaman inventory!");

        String pageTitle = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(pageTitle, "Products", "Judul halaman bukan Products!");
    }

    // 2. Soft Assert
    @Test(priority = 2)
    public void testLoginSoftAssert() {
        doLogin("standard_user", "secret_sauce");

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "URL tidak mengandung inventory.html");
        softAssert.assertEquals(driver.findElement(By.className("title")).getText(),
                "Products", "Judul halaman tidak sesuai");
        softAssert.assertTrue(driver.findElement(By.className("shopping_cart_link")).isDisplayed(),
                "Ikon cart tidak tampil");

        softAssert.assertAll();
    }

    // 3. DataProvider dari Excel
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = "src/test/resources/testdata/login-data.xlsx";
        return ExcelUtils.getTestData(filePath, "sheet1");
    }

    // 4. Data-Driven Test
    @Test(priority = 3, dataProvider = "loginData")
    public void testLoginDataDriven(String testCase, String username, String password, String expectedResult) {
        doLogin(username, password);

        if (expectedResult.equalsIgnoreCase("SUCCESS")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                    testCase + " gagal: harusnya berhasil masuk halaman inventory");
        } else {
            boolean isErrorVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();
            Assert.assertTrue(isErrorVisible,
                    testCase + " gagal: pesan error harusnya tampil");
        }
    }
}