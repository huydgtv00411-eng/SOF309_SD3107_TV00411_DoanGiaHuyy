package com.example.app.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CrudPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Đổi locator theo trang CRUD của website.
    private final By inputName = By.id("name");
    private final By saveButton = By.id("saveButton");
    private final By editButton = By.id("editButton");
    private final By deleteButton = By.id("deleteButton");

    public CrudPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String url) {
        driver.get(url);
    }

    public void add(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputName)).sendKeys(name);
        driver.findElement(saveButton).click();
    }

    public void edit() {
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
    }

    public void delete() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
    }
}
