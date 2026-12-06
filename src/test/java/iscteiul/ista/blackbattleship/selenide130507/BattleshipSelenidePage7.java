package iscteiul.ista.blackbattleship.selenide130507;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Selenide Page Object (Page Factory) for US07:
 * Randomizes the player's fleet placement and validates ship/cell counts.
 */
public class BattleshipSelenidePage7 {

    @FindBy(css = ".placeships-variant__randomly .placeships-variant-link")
    private SelenideElement randomiseButton;

    @FindBy(css = ".battlefield__self .ship-box")
    private ElementsCollection placedShips;

    @FindBy(css = ".battlefield__self td.battlefield-cell__busy")
    private ElementsCollection occupiedCells;

    @Step("Open battleship-game.org in English")
    public BattleshipSelenidePage7 openPage() {
        open("https://battleship-game.org/en/");
        randomiseButton.shouldBe(visible);
        return page(this);
    }

    @Step("Click 'Randomise' button")
    public void clickRandomise() {
        randomiseButton.shouldBe(visible).click();
    }

    @Step("Verify fleet has 10 ships occupying 20 cells")
    public void verifyFleetCounts(int expectedShips, int expectedCells) {
        placedShips.shouldHave(size(expectedShips));
        occupiedCells.shouldHave(size(expectedCells));
    }
}
