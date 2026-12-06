package iscteiul.ista.blackbattleship.selenide130507;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Selenide Page Object (Page Factory) for US04:
 * Starts a match via the "Play" button and verifies the active game state.
 */
public class BattleshipSelenidePage4 {

    @FindBy(css = "div.battlefield-start-button")
    private SelenideElement playButton;

    @FindBy(css = ".notification__init")
    private SelenideElement initNotification;

    @FindBy(css = "div.leave")
    private SelenideElement leaveGameContainer;

    @Step("Open battleship-game.org in English")
    public BattleshipSelenidePage4 openPage() {
        open("https://battleship-game.org/en/");
        playButton.shouldBe(visible);
        return page(this);
    }

    @Step("Get initial notification text")
    public String getInitialNotificationText() {
        return initNotification.shouldBe(visible).getText();
    }

    @Step("Click 'Play' button")
    public void clickPlay() {
        playButton.shouldBe(visible).click();
    }

    @Step("Verify 'Leave the game' option is visible")
    public boolean isLeaveGameVisible() {
        return leaveGameContainer.shouldBe(visible).isDisplayed();
    }
}
