package com.example.app.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Đổi các ID này theo form đăng ký thực tế.
    private final By name = By.id("name");
    private final By email = By.id("email");
    private final By password = By.id("password");
    private final By registerButton = By.id("registerButton");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String url) {
        driver.get(url);
    }

    public void register(String fullName, String mail, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys(fullName);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(registerButton).click();
    }
}
