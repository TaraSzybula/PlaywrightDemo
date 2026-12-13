package tests;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.BaseTest;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SelectOnlyComboboxExampleTest extends BaseTest {

    @Test(description = "")
    void shouldChooseOptionForCustomDropdown() {
        page.navigate("https://www.w3.org/WAI/ARIA/apg/patterns/combobox/examples/combobox-select-only/");

        var favoriteFruitSelectComboBox = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Favorite Fruit").setExact(true));
        assertThat(favoriteFruitSelectComboBox).hasText("Choose a Fruit");

        favoriteFruitSelectComboBox.click();

        var favoriteFruitListBoxOption = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Apple").setExact(true));

        favoriteFruitListBoxOption.click();

        assertThat(favoriteFruitSelectComboBox).hasText("Apple");
    }
}
