package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit) para a User Story 1:
 * Valida a alteração de idioma da interface através da Page Object Class {@link UserStory1}.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1;

    /**
     * Inicializa o WebDriver Chrome antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory1 = new UserStory1(driver);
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
     * Testa se ao selecionar "Português" o URL e os textos da página mudam para português.
     */
    @Test
    public void testChangeInterfaceLanguageToPortuguese() throws InterruptedException {
        userStory1.open();
        String initialLabel = userStory1.getSelfGridLabel();
        Thread.sleep(1000);

        userStory1.selectPortugueseLanguage();
        Thread.sleep(1500);

        assertTrue(userStory1.getCurrentUrl().contains("/pt/"), "O URL deve passar a conter '/pt/'.");
        assertNotEquals(initialLabel, userStory1.getSelfGridLabel(), "A etiqueta do tabuleiro deve ser traduzida.");
    }
}