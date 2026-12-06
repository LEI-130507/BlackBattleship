package iscteiul.ista.blackbattleship.selenide130507;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Selenide Page Object (Page Factory) for US01:
 * Opens the language dropdown and switches the interface language to Portuguese.
 */
public class BattleshipSelenidePage1 {

    @FindBy(css = "ul.langs li.lang__selected a.lang-link")
    private SelenideElement activeLanguageSelector;

    @FindBy(css = "li.lang__pt a.lang-link")
    private SelenideElement portugueseLanguageLink;

    @FindBy(css = ".battlefield__self .battlefield-label")
    private SelenideElement selfGridLabel;

    @Step("Open battleship-game.org in English")
    public BattleshipSelenidePage1 openPage() {
        open("https://battleship-game.org/en/");
        activeLanguageSelector.shouldBe(visible);
        return page(this);
    }

    @Step("Open language dropdown and select Portuguese")
    public void switchToPortuguese() {
        activeLanguageSelector.shouldBe(visible).click();
        portugueseLanguageLink.shouldBe(visible).click();
        webdriver().shouldHave(urlContaining("/pt/"));
    }

    @Step("Get self grid label text")
    public String getSelfGridLabelText() {
        return selfGridLabel.shouldBe(visible).getText();
    }
}