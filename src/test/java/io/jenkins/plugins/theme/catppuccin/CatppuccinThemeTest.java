package io.jenkins.plugins.theme.catppuccin;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import io.jenkins.plugins.thememanager.ThemeManagerPageDecorator;
import io.jenkins.plugins.thememanager.ThemeSelection;
import java.util.stream.Stream;
import org.htmlunit.Page;
import org.htmlunit.html.HtmlElement;
import org.htmlunit.html.HtmlForm;
import org.htmlunit.html.HtmlPage;
import org.htmlunit.html.HtmlRadioButtonInput;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;

@WithJenkins
class CatppuccinThemeTest {

    private static JenkinsRule j;

    @BeforeAll
    static void beforeAll(JenkinsRule rule) {
        j = rule;
    }

    static Stream<Arguments> themeProvider() {
        return Stream.of(
                arguments(
                        new CatppuccinFrappeTheme(),
                        "catppuccin-frappe",
                        "Catppuccin Frappe",
                        CatppuccinFrappeTheme.CSS),
                arguments(new CatppuccinLatteTheme(), "catppuccin-latte", "Catppuccin Latte", CatppuccinLatteTheme.CSS),
                arguments(
                        new CatppuccinMacchiatoTheme(),
                        "catppuccin-macchiato",
                        "Catppuccin Macchiato",
                        CatppuccinMacchiatoTheme.CSS),
                arguments(
                        new CatppuccinMochaTheme(), "catppuccin-mocha", "Catppuccin Mocha", CatppuccinMochaTheme.CSS));
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("themeProvider")
    void themeIsPresentAndApplies(ThemeManagerFactory theme, String themeKey, String displayName, String cssFile)
            throws Exception {
        try (JenkinsRule.WebClient wc = j.createWebClient()) {
            HtmlPage appearancePage = wc.goTo("manage/appearance/");

            HtmlElement picker =
                    appearancePage.querySelector(".app-theme-picker__picker[data-theme='" + themeKey + "']");
            assertThat("Theme picker should be present for " + displayName, picker, is(notNullValue()));

            HtmlRadioButtonInput lightRadio = appearancePage.querySelector(
                    "input[type='radio'][data-theme='" + themeKey + "'][data-theme-role='light']");
            assertThat("Light theme radio button should be present for " + displayName, lightRadio, is(notNullValue()));

            HtmlRadioButtonInput darkRadio = appearancePage.querySelector(
                    "input[type='radio'][data-theme='" + themeKey + "'][data-theme-role='dark']");
            assertThat("Dark theme radio button should be present for " + displayName, darkRadio, is(notNullValue()));

            lightRadio.setChecked(true);
            darkRadio.setChecked(true);
            HtmlForm form = appearancePage.getFormByName("config");
            j.submit(form);

            ThemeSelection selection = ThemeManagerPageDecorator.get().getTheme();
            assertThat(selection, is(notNullValue()));
            assertThat(selection.getLight().getClass(), is(theme.getClass()));
            assertThat(selection.getDark().getClass(), is(theme.getClass()));

            HtmlPage homePage = wc.goTo("");
            assertThat(homePage.getDocumentElement().getAttribute("data-theme"), is(themeKey));

            HtmlElement cssLink =
                    homePage.querySelector("link[rel='stylesheet'][href*='/theme-catppuccin/" + cssFile + "']");
            assertThat("Theme stylesheet link should be included", cssLink, is(notNullValue()));

            String href = cssLink.getAttribute("href");
            assertThat(
                    "Theme stylesheet link should include version",
                    href,
                    matchesPattern(".*/theme-catppuccin/" + cssFile + "\\?v=[0-9a-f]{16}"));

            Page cssPage = wc.getPage(homePage.getFullyQualifiedUrl(href));
            assertThat(cssPage.getWebResponse().getStatusCode(), is(200));
        }
    }

    @Test
    void unknownCssReturnsNotFound() throws Exception {
        try (JenkinsRule.WebClient wc = j.createWebClient()) {
            wc.assertFails("theme-catppuccin/nonexistent.css", 404);
        }
    }
}
