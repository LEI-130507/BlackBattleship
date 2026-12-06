package iscteiul.ista.blackbattleship.selenide130507;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Selenide Page Object (Page Factory) for US03:
 * Selects the "friend" opponent mode and retrieves the shareable invite URL.
 */
public class BattleshipSelenidePage3 {

    @FindBy(css = "a.battlefield-start-choose_rival-variant-link__connect")
    private SelenideElement friendOptionLink;

    @FindBy(css = "input.battlefield-start-choose_rival-variant-url-input")
    private SelenideElement inviteUrlInput;

    @FindBy(css = ".battlefield-start-ships_types-gap")
    private SelenideElement fleetTypesSection;

    @Step("Open battleship-game.org in English")
    public BattleshipSelenidePage3 openPage() {
        open("https://battleship-game.org/en/");
        friendOptionLink.shouldBe(visible);
        return page(this);
    }

    @Step("Select 'friend' opponent option")
    public void selectFriendOpponent() {
        friendOptionLink.shouldBe(visible).click();
    }

    @Step("Retrieve generated invite URL")
    public String getInviteUrl() {
        return inviteUrlInput.shouldBe(visible).getValue();
    }

    @Step("Verify fleet type selector is visible")
    public boolean isFleetTypeVisible() {
        return fleetTypesSection.shouldBe(visible).isDisplayed();
    }
}