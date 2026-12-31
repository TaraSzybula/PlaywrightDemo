package tests;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.Cookie;
import framework.BaseTest;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AuthenticationSessionTest extends BaseTest {

    private static final String BASE_URL = "https://the-internet.herokuapp.com";
    private static final String LOGIN_URL = BASE_URL + "/login";
    private static final String SECURE_URL = BASE_URL + "/secure";

    private static final String USERNAME = "tomsmith";
    private static final String PASSWORD = "SuperSecretPassword!";

    private static final String SECURE_AREA_NO_ACCESS_TEXT = "You must login to view the secure area!";
    private static final String SECURE_AREA_LOGOUT_TEXT = "You logged out of the secure area!";

    private static final String USERNAME_LABEL = "Username";
    private static final String PASSWORD_LABEL = "Password";
    private static final String LOGIN_BUTTON_TEXT = "Login";
    private static final String LOGOUT_BUTTON_TEXT = "Logout";


    @Test
    void shouldDenyAccessToSecureAreaForUnauthenticatedUser() {

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );

        page.navigate(SECURE_URL);
        System.out.println(
                page.locator("button[type=submit]").ariaSnapshot()
        );
        assertThat(page).hasURL(LOGIN_URL);
        assertThat(notificationRegion).containsText(SECURE_AREA_NO_ACCESS_TEXT);

        assertThat(loginButton).isVisible();
    }

    @Test
    void shouldRemainAuthenticatedAfterPageReload() {

        page.navigate(LOGIN_URL);

        Locator usernameInput = page.getByLabel(USERNAME_LABEL);
        Locator passwordInput = page.getByLabel(PASSWORD_LABEL);
        Locator loggedInUserText = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("#username")));
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));

        page.reload();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));
        assertThat(loggedInUserText).isVisible();
    }

    @Test
    void shouldDenyAccessToSecureAreaAfterLogout() {

        page.navigate(LOGIN_URL);

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator usernameInput = page.getByLabel(USERNAME_LABEL);
        Locator passwordInput = page.getByLabel(PASSWORD_LABEL);
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );
        Locator loggedInUserText = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("#username")));
        Locator logoutLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(LOGOUT_BUTTON_TEXT).setExact(true));

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));
        assertThat(loggedInUserText).isVisible();

        logoutLink.click();

        assertThat(page).hasURL(LOGIN_URL);
        assertThat(notificationRegion).containsText(SECURE_AREA_LOGOUT_TEXT);

        page.navigate(SECURE_URL);

        assertThat(page).hasURL(LOGIN_URL);
        assertThat(notificationRegion).containsText(SECURE_AREA_NO_ACCESS_TEXT);
    }

    @Test
    void shouldShareAuthenticationAcrossPages() {

        page.navigate(LOGIN_URL);

        Locator usernameInput = page.getByLabel(USERNAME_LABEL);
        Locator passwordInput = page.getByLabel(PASSWORD_LABEL);
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );
        Locator loggedInUserText = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("#username")));

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));

        try (Page separatePage = page.context().newPage()) {
            Locator loggedInUserTextSeparatePage = separatePage.getByRole(AriaRole.PARAGRAPH)
                    .filter(new Locator.FilterOptions()
                            .setHas(separatePage.locator("#username")));

            separatePage.navigate(SECURE_URL);

            assertThat(separatePage).hasURL(SECURE_URL);
            assertThat(loggedInUserTextSeparatePage).hasText(String.format("Logged in as %s", USERNAME));
        }
    }

    @Test
    void shouldNotShareAuthenticationAcrossBrowserContexts() {

        page.navigate(LOGIN_URL);

        Locator usernameInput = page.getByLabel(USERNAME_LABEL);
        Locator passwordInput = page.getByLabel(PASSWORD_LABEL);
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );
        Locator loggedInUserText = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("#username")));

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));

        try (BrowserContext separateBrowserContext = page.context().browser().newContext()) {
            Page separatePage = separateBrowserContext.newPage();

            Locator notificationRegionSeparatePage = separatePage.getByRole(AriaRole.REGION);

            separatePage.navigate(SECURE_URL);

            assertThat(separatePage).hasURL(LOGIN_URL);
            assertThat(notificationRegionSeparatePage).containsText(SECURE_AREA_NO_ACCESS_TEXT);

            page.reload();

            assertThat(page).hasURL(SECURE_URL);
            assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));
        }
    }

    @Test
    void checkCookiesBeforeLoginAfterLoginAfterLogout() {

        page.navigate(LOGIN_URL);

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator usernameInput = page.getByLabel(USERNAME_LABEL);
        Locator passwordInput = page.getByLabel(PASSWORD_LABEL);
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );
        Locator loggedInUserText = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("#username")));
        Locator logoutLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Logout").setExact(true));

        List<Cookie> cookiesListBeforeLogin = page.context().cookies();

        System.out.println("Cookies before login:");
        showCookies(cookiesListBeforeLogin);

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));

        List<Cookie> cookiesListAfterLogin = page.context().cookies();

        System.out.println("Cookies after login:");
        showCookies(cookiesListAfterLogin);

        logoutLink.click();

        assertThat(page).hasURL(LOGIN_URL);
        assertThat(notificationRegion).containsText(SECURE_AREA_LOGOUT_TEXT);

        List<Cookie> cookiesListAfterLogout = page.context().cookies();

        System.out.println("Cookies after logout:");
        showCookies(cookiesListAfterLogout);
    }


    @Test
    void shouldNotAllowAccessToSecureAreaAfterCookieDeletion() {
        page.navigate(LOGIN_URL);

        Locator notificationRegion = page.getByRole(AriaRole.REGION);
        Locator usernameInput = page.getByLabel(USERNAME_LABEL);
        Locator passwordInput = page.getByLabel(PASSWORD_LABEL);
        Locator loginButton = page.getByRole(AriaRole.BUTTON)
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^\\s*Login\\s*$"))
                );
        Locator loggedInUserText = page.getByRole(AriaRole.PARAGRAPH)
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("#username")));

        BrowserContext context = page.context();

        usernameInput.fill(USERNAME);
        passwordInput.fill(PASSWORD);
        loginButton.click();

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));

        Assertions.assertThat(context.cookies())
                .extracting(cookie -> cookie.name)
                .contains("rack.session");

        context.clearCookies(new BrowserContext.ClearCookiesOptions().setName("rack.session"));

        Assertions.assertThat(context.cookies())
                .extracting(cookie -> cookie.name)
                .doesNotContain("rack.session");

        assertThat(page).hasURL(SECURE_URL);
        assertThat(loggedInUserText).hasText(String.format("Logged in as %s", USERNAME));

        page.reload();

        assertThat(page).hasURL(LOGIN_URL);
        assertThat(notificationRegion).containsText(SECURE_AREA_NO_ACCESS_TEXT);
    }

    private void showCookies(List<Cookie> cookies) {
        cookies.forEach(cookie -> {
            System.out.println(cookie.name);
            System.out.println(cookie.domain);
            System.out.println(cookie.path);
            System.out.println(cookie.expires);
            System.out.println(cookie.httpOnly);
            System.out.println(cookie.secure);
            System.out.println(cookie.sameSite);
            System.out.println();
        });
    }
}
