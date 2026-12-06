package framework.browser;

import com.microsoft.playwright.Browser;

import java.util.Objects;

public final class BrowserManager implements AutoCloseable {

    private final BrowserProvider provider;
    private Browser browser;

    public BrowserManager(BrowserProvider provider) {
        this.provider = Objects.requireNonNull(provider);
    }

    public void start(BrowserConfig config) {
        if (browser != null) {
            throw new IllegalStateException(
                    "Browser is already started"
            );
        }

        browser = provider.create(config);
    }

    public Browser getBrowser() {
        if (browser == null) {
            throw new IllegalStateException(
                    "Browser is not started"
            );
        }

        return browser;
    }

    @Override
    public void close() {
        if (browser != null) {
            try {
                browser.close();
            } finally {
                browser = null;
            }
        }
    }
}
