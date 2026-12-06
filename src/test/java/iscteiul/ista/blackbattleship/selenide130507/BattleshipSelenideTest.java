package iscteiul.ista.blackbattleship.selenide130507;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Selenide + Allure acceptance test suite for LEI-130507 (US01, US03, US04, US07).
 */
@Epic("BlackBattleship Acceptance Tests")
@Feature("LEI-130507 User Stories (Selenide)")
public class BattleshipSelenideTest {

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    @Test
    @Story("US01 - Change Interface Language")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US01: Switch interface language from English to Portuguese")
    @Description("Opens the language selector dropdown and switches the game interface to Portuguese (/pt/).")
    public void testChangeInterfaceLanguageToPortuguese() {
        BattleshipSelenidePage1 page1 = page(BattleshipSelenidePage1.class).openPage();
        String initialLabel = page1.getSelfGridLabelText();

        page1.switchToPortuguese();

        assertNotEquals(initialLabel, page1.getSelfGridLabelText(), "Grid label should be translated to Portuguese.");
    }

    @Test
    @Story("US03 - Create Private Game Invite Link")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US03: Generate invite link for a private match with a friend")
    @Description("Selects the 'friend' opponent option and verifies a valid invite URL and fleet type selector appear.")
    public void testCreatePrivateGameInviteLink() {
        BattleshipSelenidePage3 page3 = page(BattleshipSelenidePage3.class).openPage();

        page3.selectFriendOpponent();

        String inviteUrl = page3.getInviteUrl();
        assertNotNull(inviteUrl, "Invite URL must not be null.");
        assertTrue(inviteUrl.contains("battleship-game.org"), "Invite URL must point to battleship-game.org.");
        assertTrue(page3.isFleetTypeVisible(), "Fleet type options must be visible.");
    }

    @Test
    @Story("US04 - Start Random Match")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US04: Start matchmaking via Play button")
    @Description("Verifies initial placement notification, clicks Play, and confirms 'Leave the game' becomes visible.")
    public void testStartRandomMatch() {
        BattleshipSelenidePage4 page4 = page(BattleshipSelenidePage4.class).openPage();
        assertEquals("Place the ships.", page4.getInitialNotificationText());

        page4.clickPlay();

        assertTrue(page4.isLeaveGameVisible(), "'Leave the game' option should be visible after starting a match.");
    }

    @Test
    @Story("US07 - Random Fleet Placement")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US07: Randomise fleet placement on player grid")
    @Description("Clicks 'Randomise' and confirms 10 ships occupy 20 cells on the player's grid.")
    public void testRandomiseFleetPlacement() {
        BattleshipSelenidePage7 page7 = page(BattleshipSelenidePage7.class).openPage();

        page7.clickRandomise();

        page7.verifyFleetCounts(10, 20);
    }
}
