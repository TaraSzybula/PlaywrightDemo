package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import framework.BaseTest;
import org.assertj.core.api.Assertions;
import org.opentest4j.AssertionFailedError;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.setDefaultAssertionTimeout;

public class CreateUserTest extends BaseTest {

    @Test(description = "Checking multiple options in Technical skills list")
    void checkMultipleOptionsCheck() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Create User Profile</title>
                    </head>
                    <body>
                        <label for="techskills">Technical skills</label>
                        <div>
                            <select id="techskills" name="techskills" multiple>
                                <option value="java" selected>Java</option>
                                <option value="js">JavaScript</option>
                                <option value="ts">TypeScript</option>
                                <option value="python">Python</option>
                                <option value="sql">SQL</option>
                            </select>
                        </div>
                    </body>
                </html>
                """);

        Locator technicalSkillsSelect = page.getByRole(AriaRole.LISTBOX, new Page.GetByRoleOptions().setName("Technical skills"));

        technicalSkillsSelect.selectOption(new SelectOption[] {
                new SelectOption().setValue("java"),
                new SelectOption().setValue("ts"),
                new SelectOption().setValue("sql")
        });
        assertThat(technicalSkillsSelect).hasValues(new String[] {"java", "ts", "sql"});
    }

    @Test(description = "Checking chosen options are substituted by another one after performing another selectOption()")
    void shouldChooseOnlySpecifiedOptionAfterApplyingSelectOptionAgain() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Create User Profile</title>
                    </head>
                    <body>
                        <label for="techskills">Technical skills</label>
                        <div>
                            <select id="techskills" name="techskills" multiple>
                                <option value="java" selected>Java</option>
                                <option value="js">JavaScript</option>
                                <option value="ts">TypeScript</option>
                                <option value="python">Python</option>
                                <option value="sql">SQL</option>
                            </select>
                        </div>
                    </body>
                </html>
                """);

        Locator technicalSkillsSelect = page.getByRole(AriaRole.LISTBOX, new Page.GetByRoleOptions().setName("Technical skills"));

        technicalSkillsSelect.selectOption(new SelectOption[] {
                new SelectOption().setValue("java"),
                new SelectOption().setValue("ts"),
                new SelectOption().setValue("sql")
        });
        System.out.println(technicalSkillsSelect.inputValue());
        assertThat(technicalSkillsSelect).hasValues(new String[] {"java", "ts", "sql"});

        technicalSkillsSelect.selectOption(
                new SelectOption().setValue("python")
        );
        assertThat(technicalSkillsSelect).hasValues(new String[] {"python"});
    }

    @Test(description = "Checking that TimeoutError exception fires when passed option is not existing in select")
    void shouldThrowExceptionWhenNonexistingOptionPassed() {
        page.onPageError(error -> {
            System.out.println("Browser JS error: " + error);
        });
        page.setContent("""
                <!DOCTYPE html>
                <html lang="en">
                    <head>
                        <title>Create User Profile</title>
                    </head>
                    <body>
                        <label for="techskills">Technical skills</label>
                        <div>
                            <select id="techskills" name="techskills" multiple>
                                <option value="java" selected>Java</option>
                                <option value="js">JavaScript</option>
                                <option value="ts">TypeScript</option>
                                <option value="python">Python</option>
                                <option value="sql">SQL</option>
                            </select>
                        </div>
                    </body>
                </html>
                """);

        Locator technicalSkillsSelect = page.getByRole(AriaRole.LISTBOX, new Page.GetByRoleOptions().setName("Technical skills"));
        assertThat(technicalSkillsSelect).hasValue("java");

//        Assertions.assertThatThrownBy(
//                () -> technicalSkillsSelect.selectOption(
//                        new SelectOption().setValue("ruby")
//                )
//        ).isInstanceOf(TimeoutError.class);

        technicalSkillsSelect.selectOption(new SelectOption().setValue("ruby"), new Locator.SelectOptionOptions().setTimeout(3_000));
    }
}
