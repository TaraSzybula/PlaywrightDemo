package framework;

import com.microsoft.playwright.*;
import framework.browser.*;
import org.testng.annotations.*;

import java.util.Arrays;

public abstract class BaseTest {

    private Playwright playwright;
    private BrowserManager browserManager;

    private BrowserContext browserContext;
    protected Page page;

    @BeforeClass(alwaysRun = true)
    @Parameters("browser")
    public void setUpClass(@Optional ("chromium") String browserName) {
        playwright = Playwright.create();

        BrowserProvider provider = new BrowserProvider(playwright);

        browserManager = new BrowserManager(provider);

        browserManager.start(BrowserConfig.from(browserName));
    }

    @BeforeMethod(alwaysRun = true)
    public void setUpTest() {
        browserContext = browserManager.getBrowser().newContext();
        page = browserContext.newPage();
        page.setDefaultTimeout(15_000);
    }

    @AfterMethod(alwaysRun = true)
    public void testDownTest() {
        BrowserContext currentContext = browserContext;

        page = null;
        browserContext = null;

        if (currentContext != null) {
            currentContext.close();
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        try {
            if (browserManager != null) {
                browserManager.close();
            }
        } finally {
            if (playwright != null) {
                playwright.close();
            }
        }
    }
}
