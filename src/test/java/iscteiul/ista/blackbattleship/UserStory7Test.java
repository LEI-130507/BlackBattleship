package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 7:
 * Valida o posicionamento aleatório da frota através da Page Object Class {@link UserStory7}.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7;

    /**
     * Inicializa o WebDriver Chrome antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory7 = new UserStory7(driver);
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
     * Testa se ao clicar em "Randomise" os 10 navios (20 células) ficam posicionados no tabuleiro.
     */
    @Test
    public void testRandomiseFleetPlacement() throws InterruptedException {
        userStory7.open();
        Thread.sleep(1000);

        userStory7.clickRandomise();
        Thread.sleep(1000);

        assertEquals(10, userStory7.getPlacedShipsCount(), "A frota deve conter exatamente 10 navios.");
        assertEquals(20, userStory7.getOccupiedCellsCount(), "Os 10 navios devem ocupar exatamente 20 células.");
    }
}
