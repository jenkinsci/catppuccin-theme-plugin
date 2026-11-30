package io.jenkins.plugins.theme.catppuccin;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import org.jenkinsci.Symbol;
import org.kohsuke.stapler.DataBoundConstructor;

public class CatppuccinMacchiatoTheme extends CatppuccinTheme {

    static final String CSS = "catppuccin-macchiato.css";

    @DataBoundConstructor
    public CatppuccinMacchiatoTheme() {
        // Stapler
    }

    @Extension
    @Symbol("catppuccinMacchiato")
    public static class DescriptorImpl extends CatppuccinThemeDescriptor {

        @Override
        public String getThemeKey() {
            return "catppuccin-macchiato";
        }

        @Override
        public ThemeManagerFactory getInstance() {
            return new CatppuccinMacchiatoTheme();
        }

        @Override
        public String getThemeCssSuffix() {
            return CSS;
        }

        @NonNull
        @Override
        public String getDisplayName() {
            return "Catppuccin Macchiato";
        }
    }
}
