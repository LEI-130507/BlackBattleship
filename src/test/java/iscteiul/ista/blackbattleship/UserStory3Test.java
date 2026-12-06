package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 3:
 * Valida a criação de convite privado para jogar com um amigo através de {@link UserStory3}.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3;

    /**
     * Inicializa o WebDriver Chrome antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory3 = new UserStory3(driver);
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
     * Testa se ao selecionar "friend" é gerado um URL de convite válido e exibido o tipo de frota.
     */
    @Test
    public void testCreatePrivateGameInviteLink() throws InterruptedException {
        userStory3.open();
        Thread.sleep(1000);

        userStory3.selectFriendOpponent();
        Thread.sleep(1500);

        String inviteUrl = userStory3.getInviteUrl();
        assertNotNull(inviteUrl, "O link de convite não pode ser nulo.");
        assertTrue(inviteUrl.contains("battleship-game.org"), "O link de convite deve pertencer ao domínio battleship-game.org.");
        assertTrue(userStory3.isFleetTypeSelectionVisible(), "As opções de frota devem ficar visíveis para partida com amigo.");
    }
}