package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 3:
 * Criação de uma sala privada contra um amigo e geração do link de convite partilhável.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By friendOptionLink = By.cssSelector("a.battlefield-start-choose_rival-variant-link__connect");
    private final By inviteUrlInput = By.cssSelector("input.battlefield-start-choose_rival-variant-url-input");
    private final By fleetTypesSection = By.cssSelector(".battlefield-start-ships_types-gap");

    /**
     * Construtor da classe Page Object UserStory3.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo de Batalha Naval.
     */
    public void open() {
        driver.get("https://battleship-game.org/en/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(friendOptionLink));
    }

    /**
     * Seleciona a opção "friend" para gerar um link de convite.
     */
    public void selectFriendOpponent() {
        WebElement friendLink = wait.until(ExpectedConditions.elementToBeClickable(friendOptionLink));
        friendLink.click();
    }

    /**
     * Obtém o URL de convite gerado na caixa de texto de partilha.
     *
     * @return link de convite completo para enviar ao adversário
     */
    public String getInviteUrl() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(inviteUrlInput));
        return input.getAttribute("value");
    }

    /**
     * Verifica se o seletor de tipo de frota ("Russian" / "classic") ficou visível ao escolher "friend".
     *
     * @return true se a seleção de tipo de frota estiver visível
     */
    public boolean isFleetTypeSelectionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fleetTypesSection)).isDisplayed();
    }
}