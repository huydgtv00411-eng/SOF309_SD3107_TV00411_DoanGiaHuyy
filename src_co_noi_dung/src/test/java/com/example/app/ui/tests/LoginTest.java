package com.example.app.ui.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.example.app.ui.pages.LoginPage;

@Listeners(com.example.app.listeners.TestListener.class)
public class LoginTest {

    @BeforeMethod
    public void setUp() {
        DriverManager.createDriver();
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"student1", "password1"},
            {"student2", "password2"}
        };
    }

    @Test(dataProvider = "loginData", groups = "smoke")
    public void testOpenLoginPage(String username, String password) {
        LoginPage page = new LoginPage(DriverManager.getDriver());

        // Thay URL bằng địa chỉ website đang chạy trên máy bạn.
        page.open("http://localhost:8080");
        // Chỉ bật dòng dưới sau khi đã sửa locator đúng HTML:
        // page.login(username, password);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.closeDriver();
    }
}
