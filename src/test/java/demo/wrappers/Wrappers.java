package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public void customSendKeys(WebDriver driver, By selector, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
            WebElement element = driver.findElement(selector);
            Thread.sleep(3000);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public long getEpochTime() {
        long epoch = System.currentTimeMillis()/1000;
        return epoch;
    }
    public String getDateTime(String formatPattern, String option, long offSetNumber) {
        LocalDateTime now = LocalDateTime.now();
        switch (option) {
            case "minusDays":
                return now.minusDays(offSetNumber).format(DateTimeFormatter.ofPattern(formatPattern));
            default:
                return now.format(DateTimeFormatter.ofPattern(formatPattern));
        }
    }
    public void selectOptionRadioButton(WebDriver driver, String experience) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(text(), '"+ experience +"')]/../../../div)[1]")));
            WebElement element = driver.findElement(By.xpath("(//span[contains(text(), '"+ experience +"')]/../../../div)[1]"));
            element.click();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void selectOptionsCheckBox(WebDriver driver, List<String> optionsToSelect) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            for (String option : optionsToSelect) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(text(), 'learned in Crio.Do')]/../../../..//span[contains(text(), '"+ option +"')]/../../../div)[1]")));
                driver.findElement(By.xpath("(//span[contains(text(), 'learned in Crio.Do')]/../../../..//span[contains(text(), '"+ option +"')]/../../../div)[1]")).click();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void selectOptionDropdown(WebDriver driver, String title) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Choose')]")));
            driver.findElement(By.xpath("//span[contains(text(), 'Choose')]")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[text()='"+ title +"']/..")));
            driver.findElement(By.xpath("//div[@role='option']//span[text()='"+ title +"']/..")).click();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void alertAction(WebDriver driver, String action) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            switch (action) {
                case "accept":
                    alert.accept();
                default:
                    alert.dismiss();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void clickOnButton(WebDriver driver, By selector, String type) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
            driver.findElement(selector).click();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public String getTextMessage(WebDriver driver, By selector, String message) {
        String ans="";
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
            WebElement successMessage = driver.findElement(selector);
            ans=successMessage.getText();
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return ans;
    }
}
