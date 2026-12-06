package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class para a User Story 7:
 * Posicionamento aleatório da frota no tabuleiro do jogador ("Randomise").
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By randomiseButton = By.cssSelector(".placeships-variant__randomly .placeships-variant-link");
    private final By busyCells = By.cssSelector(".battlefield__self td.battlefield-cell__busy");
    private final By shipBoxes = By.cssSelector(".battlefield__self .ship-box");

    /**
     * Construtor da classe Page Object UserStory7.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página principal do jogo de Batalha Naval.
     */
    public void open() {
        driver.get("https://battleship-game.org/en/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(randomiseButton));
    }

    /**
     * Clica no botão "Randomise" para gerar automaticamente uma disposição válida da frota.
     */
    public void clickRandomise() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(randomiseButton));
        button.click();
    }

    /**
     * Devolve o número de células ocupadas por navios no tabuleiro próprio.
     *
     * @return quantidade de células ocupadas (20 numa frota completa)
     */
    public int getOccupiedCellsCount() {
        List<WebElement> cells = driver.findElements(busyCells);
        return cells.size();
    }

    /**
     * Devolve o número de navios posicionados no tabuleiro próprio.
     *
     * @return quantidade de navios (10 na frota padrão)
     */
    public int getPlacedShipsCount() {
        List<WebElement> ships = driver.findElements(shipBoxes);
        return ships.size();
    }
}