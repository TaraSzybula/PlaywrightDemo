package framework.browser;

import java.util.Locale;

public record BrowserConfig(
        Engine engine,
        boolean headless
) {
    public enum Engine {
        CHROMIUM,
        FIREFOX,
        WEBKIT
    }

    public static BrowserConfig from(String browserName) {
        Engine engine = Engine.valueOf(
                browserName.trim().toUpperCase(Locale.ROOT)
        );

        return new BrowserConfig(engine, false);
    }
}
