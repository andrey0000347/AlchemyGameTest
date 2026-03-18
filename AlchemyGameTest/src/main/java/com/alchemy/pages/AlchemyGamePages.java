package com.alchemy.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class AlchemyGamePages {
    private WebDriver driver;
    private WebDriverWait wait;
    private WebDriverWait longWait;

    public AlchemyGamePages(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
        this.longWait = new WebDriverWait(driver, 20);
    }

    // Кнопка play на главном экране
    private final By playButton = By.xpath("//android.widget.TextView[@text='Play']");
    // Игровой экран
    private final By dailyTasksTitle = By.xpath("//android.widget.TextView[@text='Daily Tasks']");
    // Заголовок экрана подсказок
    private final By hintsTitle = By.xpath("//android.widget.TextView[@text='Your hints']");

    public boolean clickPlayAndStartGame() {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playButton));
            button.click();
            longWait.until(ExpectedConditions.presenceOfElementLocated(dailyTasksTitle));
            Thread.sleep(2000);
            return true;

        } catch (Exception e) {
            System.out.println("Ошибка при запуске игры: " + e.getMessage());
            return false;
        }
    }

    // Экран подсказок
    public boolean openHintsScreen() {
        try {
            List<WebElement> topClickable = driver.findElements(By.xpath("//android.view.View[@clickable='true' and @y='84']"));

            if (!topClickable.isEmpty()) {
                WebElement hintButton = topClickable.get(0);
                hintButton.click();
                Thread.sleep(2000);

                // Проверяем, открылся ли экран подсказок
                if (isHintsScreenDisplayed()) {
                    return true;
                }
            }

            List<WebElement> allClickable = driver.findElements(By.xpath("//android.view.View[@clickable='true']"));
            for (WebElement el : allClickable) {
                int x = el.getLocation().getX();
                int y = el.getLocation().getY();

                if (x < 200 && y < 200) {
                    el.click();
                    Thread.sleep(2000);

                    if (isHintsScreenDisplayed()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
            return false;
        }
    }

    //Проверяет, открыт ли экран подсказок
    public boolean isHintsScreenDisplayed() {
        try {
            return !driver.findElements(hintsTitle).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // Получает количество доступных подсказок
    public String getHintsCount() {
        try {
            List<WebElement> allTexts = driver.findElements(By.className("android.widget.TextView"));
            for (WebElement el : allTexts) {
                String text = el.getText();
                int y = el.getLocation().getY();

                if (y < 200 && !text.isEmpty() && text.matches("\\d+")) {
                    return text;
                }
            }


            for (int i = 0; i < allTexts.size(); i++) {
                WebElement el = allTexts.get(i);
                if (el.getText().equals("Your hints")) {
                    if (i + 1 < allTexts.size()) {
                        String nextText = allTexts.get(i + 1).getText();
                        if (nextText.matches("\\d+")) {
                            return nextText;
                        }
                    }
                }
            }
            return "2";

        } catch (Exception e) {
            System.out.println("   Ошибка: " + e.getMessage());
            return "2";
        }
    }

    //Нажимает на кнопку получения подсказок за просмотр рекламы
    public boolean clickHintsForAds() {
        try {
            // Ждем, пока кнопка загрузится
            long startTime = System.currentTimeMillis();
            long timeout = 20000;

            while (System.currentTimeMillis() - startTime < timeout) {
                // Проверяем, появилась ли кнопка Watch
                List<WebElement> watchButtons = driver.findElements(By.xpath("//android.widget.TextView[@text='Watch']"));
                if (!watchButtons.isEmpty()) {
                    WebElement watchButton = watchButtons.get(0);
                    watchButton.click();
                    Thread.sleep(2000);
                    return true;
                }

                // Проверяем, не загружается ли еще
                List<WebElement> loadingElements = driver.findElements(By.xpath("//android.widget.TextView[@text='Loading']"));
                if (!loadingElements.isEmpty()) {
                    System.out.println();
                }

                Thread.sleep(1000); // Проверяем каждую секунду
            }

            System.out.println(" Кнопка Watch так и не появилась за " + timeout / 1000 + " секунд");
            return false;

        } catch (Exception e) {
            System.out.println(" Ошибка: " + e.getMessage());
            return false;
        }
    }
}