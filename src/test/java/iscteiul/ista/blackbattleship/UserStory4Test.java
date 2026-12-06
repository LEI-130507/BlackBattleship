package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 4:
 * Valida o arranque da partida ao clicar em "Play" através de {@link UserStory4}.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4;

    /**
     * Inicializa o WebDriver Chrome antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory4 = new UserStory4(driver);
    }

    /**
     * Encerra a sessão do browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa se ao clicar em "Play" o jogo entra em modo de ligação/partida e ativa a opção "Leave the game".
     */
    @Test
    public void testStartRandomMatch() throws InterruptedException {
        userStory4.open();
        assertEquals("Place the ships.", userStory4.getInitialNotificationText(), "A notificação inicial deve pedir para colocar os navios.");
        Thread.sleep(1000);

        userStory4.clickPlay();
        Thread.sleep(1500);

        assertTrue(userStory4.isLeaveGameOptionVisible(), "Após clicar em Play, a opção 'Leave the game' deve ficar visível.");
    }
}