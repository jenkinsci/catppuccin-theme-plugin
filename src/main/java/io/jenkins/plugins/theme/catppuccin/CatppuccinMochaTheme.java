package io.jenkins.plugins.theme.catppuccin;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import org.jenkinsci.Symbol;
import org.kohsuke.stapler.DataBoundConstructor;

public class CatppuccinMochaTheme extends CatppuccinTheme {

    static final String CSS = "catppuccin-mocha.css";

    @DataBoundConstructor
    public CatppuccinMochaTheme() {
        // Stapler
    }

    @Extension
    @Symbol("catppuccinMocha")
    public static class DescriptorImpl extends CatppuccinThemeDescriptor {

        @Override
        public String getThemeKey() {
            return "catppuccin-mocha";
        }

        @Override
        public ThemeManagerFactory getInstance() {
            return new CatppuccinMochaTheme();
        }

        @Override
        public String getThemeCssSuffix() {
            return CSS;
        }

        @NonNull
        @Override
        public String getDisplayName() {
            return "Catppuccin Mocha";
        }
    }
}
