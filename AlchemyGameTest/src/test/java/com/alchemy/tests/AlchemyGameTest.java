package com.alchemy.tests;

import com.alchemy.pages.AlchemyGamePages;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

public class AlchemyGameTest extends AndroidConfig {

    private AlchemyGamePages alchemyGamePages;

    @BeforeMethod
    public void setUp(){
        alchemyGamePages = new AlchemyGamePages(driver);
    }

    @Test(priority = 1)
    public void testStartGame() {
        boolean gameStarted = alchemyGamePages.clickPlayAndStartGame();
        Assert.assertTrue(gameStarted, " Игра не запустилась");
    }

    @Test(priority = 2)
    public void testGetHintAndVerifyCount() {

        // Открываем экран подсказок
        boolean opened = alchemyGamePages.openHintsScreen();
        Assert.assertTrue(opened, " Не удалось открыть экран подсказок");

        // Нажимаем на получение подсказки за рекламу
        boolean hintsAdded = alchemyGamePages.clickHintsForAds();
        Assert.assertTrue(hintsAdded, " Не удалось нажать на кнопку Watch");

        // Ждем окончания рекламы или скинуть рекламу вручную
        System.out.println("Закрыть рекламу вручную");
        for (int i = 30; i > 0; i--) {
            try { Thread.sleep(1000);
            }
            catch (Exception e) {}
        }

        // Даем время на обновление
        try { Thread.sleep(3000); } catch (Exception e) {}

        // Снова открываем экран подсказок (если закрылся)
        alchemyGamePages.openHintsScreen();
        try { Thread.sleep(2000);
        } catch (Exception e) {

        }

        // Получаем количество подсказок ПОСЛЕ
        String hintsAfterStr = alchemyGamePages.getHintsCount();

        // Проверяем что количество стало 4
        Assert.assertEquals(hintsAfterStr, "4", " Количество подсказок не равно 4");

    }
}