package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 1:
 * Seleção e alteração do idioma da interface na página principal de battleship-game.org.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By selectedLangTrigger = By.cssSelector("ul.langs li.lang__selected a.lang-link");
    private final By portugueseLangLink = By.cssSelector("li.lang__pt a.lang-link");
    private final By gridLabel = By.cssSelector(".battlefield__self .battlefield-label");

    /**
     * Construtor da classe Page Object UserStory1.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo em Inglês.
     */
    public void open() {
        driver.get("https://battleship-game.org/en/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectedLangTrigger));
    }

    /**
     * Abre o menu de idiomas e clica no link do idioma Português.
     */
    public void selectPortugueseLanguage() {
        WebElement langMenuTrigger = wait.until(ExpectedConditions.elementToBeClickable(selectedLangTrigger));
        langMenuTrigger.click();
        WebElement ptLink = wait.until(ExpectedConditions.elementToBeClickable(portugueseLangLink));
        ptLink.click();
        wait.until(ExpectedConditions.urlContains("/pt/"));
    }

    /**
     * Devolve o URL atual do browser após a troca de idioma.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Devolve a etiqueta do tabuleiro próprio para confirmar que a interface foi traduzida.
     *
     * @return texto da etiqueta do tabuleiro próprio
     */
    public String getSelfGridLabel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(gridLabel)).getText();
    }
}
