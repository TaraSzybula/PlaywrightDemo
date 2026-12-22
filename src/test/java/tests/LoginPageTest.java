package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPageTest extends BaseTest {

    private static final String USERNAME = "tomsmith";
    private static final String PASSWORD = "SuperSecretPassword!";

    @Test
    void shouldLogInWithValidUsernameValidPassword() {

        page.navigate("https://the-internet.herokuapp.com/login");

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator mainContent = page.getByRole(AriaRole.MAIN);
        Locator usernameInput = mainContent.getByLabel("Username");
        Locator passwordInput = mainContent.getByLabel("Password");
        Locator loginButton = mainContent.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Login"));
        Locator logoutLink = mainContent.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Logout").setExact(true));

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL("https://the-internet.herokuapp.com/secure");
        assertThat(notificationRegion).containsText("You logged into a secure area!");

        assertThat(mainContent.getByRole(AriaRole.PARAGRAPH)).hasText(String.format("Logged in as %s", USERNAME));
        assertThat(logoutLink).isVisible();
        assertThat(logoutLink).hasAttribute("href", "/logout");
    }

    @Test
    void shouldNotLogInWithValidUsernameInvalidPassword() {

        page.navigate("https://the-internet.herokuapp.com/login");

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator mainContent = page.getByRole(AriaRole.MAIN);
        Locator usernameInput = mainContent.getByLabel("Username");
        Locator passwordInput = mainContent.getByLabel("Password");
        Locator loginButton = mainContent.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Login"));
        Locator logoutLink = mainContent.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Logout").setExact(true));

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD + "!");
        loginButton.click();


        assertThat(page).hasURL("https://the-internet.herokuapp.com/login");
        assertThat(notificationRegion).containsText("Your password is invalid!");

        assertThat(logoutLink).hasCount(0);

        assertThat(loginButton).hasText("Login");
    }

    @Test
    void shouldLogInWithValidUsernameValidPasswordUsingImplicitSubmission() {

        page.navigate("https://the-internet.herokuapp.com/login");

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator mainContent = page.getByRole(AriaRole.MAIN);
        Locator usernameInput = mainContent.getByLabel("Username");
        Locator passwordInput = mainContent.getByLabel("Password");
        Locator logoutLink = mainContent.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Logout").setExact(true));

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        passwordInput.press("Enter");

        assertThat(page).hasURL("https://the-internet.herokuapp.com/secure");
        assertThat(notificationRegion).containsText("You logged into a secure area!");

        assertThat(mainContent.getByRole(AriaRole.PARAGRAPH)).hasText(String.format("Logged in as %s", USERNAME));
        assertThat(logoutLink).hasAttribute("href", "/logout");
    }
}
