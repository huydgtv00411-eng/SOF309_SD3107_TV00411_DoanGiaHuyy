package com.example.app.listeners;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.example.app.ui.tests.DriverManager;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();

        if (driver == null) {
            return;
        }

        try {
            Path folder = Paths.get("screenshots");
            Files.createDirectories(folder);

            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destination = folder.resolve(result.getName() + ".png");
            Files.copy(source.toPath(), destination,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Đã lưu ảnh lỗi: " + destination.toAbsolutePath());
        } catch (Exception e) {
            System.out.println("Không thể chụp ảnh: " + e.getMessage());
        }
    }
}
