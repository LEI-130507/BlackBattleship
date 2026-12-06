package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 4:
 * Início de uma partida online (botão "Play") e validação da transição de estado do jogo.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playButton = By.cssSelector("div.battlefield-start-button");
    private final By initNotification = By.cssSelector(".notification__init");
    private final By leaveGameContainer = By.cssSelector("div.leave");

    /**
     * Construtor da classe Page Object UserStory4.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo de Batalha Naval.
     */
    public void open() {
        driver.get("https://battleship-game.org/en/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(playButton));
    }

    /**
     * Verifica a mensagem inicial antes de clicar em "Play".
     *
     * @return texto da notificação inicial ("Place the ships.")
     */
    public String getInitialNotificationText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(initNotification)).getText();
    }

    /**
     * Clica no botão "Play" para procurar adversário e iniciar a partida.
     */
    public void clickPlay() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playButton));
        button.click();
    }

    /**
     * Verifica se o botão/opção "Leave the game" ficou disponível após iniciar a procura de jogo.
     *
     * @return true se a opção de abandonar o jogo estiver visível
     */
    public boolean isLeaveGameOptionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(leaveGameContainer)).isDisplayed();
    }
}