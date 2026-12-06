package framework.browser;

import com.microsoft.playwright.*;

import java.util.Objects;

public final class BrowserProvider {

    private final Playwright playwright;

    public BrowserProvider(Playwright playwright) {
        this.playwright = Objects.requireNonNull(playwright);
    }

    public Browser create(BrowserConfig config) {
        BrowserType browserType = switch (config.engine()) {
            case CHROMIUM -> playwright.chromium();
            case FIREFOX -> playwright.firefox();
            case WEBKIT -> playwright.webkit();
        };

        return browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(config.headless())
        );
    }
}
