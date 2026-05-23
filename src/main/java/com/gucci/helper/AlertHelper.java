package com.gucci.helper;
import java.time.Duration;
import com.codeborne.selenide.Selenide;
import static com.codeborne.selenide.Selenide.*;

public class AlertHelper {


    public void acceptAlert() {
        Selenide.confirm();
    }


    public void dismissAlert() {
        Selenide.dismiss();
    }


    public boolean isAlertPresent() {
        try {

            switchTo().alert();
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    public void acceptAlertIfPresented() {
        if (isAlertPresent()) {
            acceptAlert();
        }
    }

    public void waitAndAcceptAlert(Duration timeout) {
        Selenide.Wait().withTimeout(timeout)
                .until(driver -> {
                    try {
                        driver.switchTo().alert();
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                });
        acceptAlert();
    }


    public String getAlertText() {
        return switchTo().alert().getText();
    }


    public void sendTextToAlert(String text) {
        switchTo().alert().sendKeys(text);
    }


    public String waitGetTextAndAcceptAlert(Duration timeout) {
        waitAndAcceptAlert(timeout);
        String alertText = getAlertText();
        acceptAlert();
        return alertText;
    }

}
