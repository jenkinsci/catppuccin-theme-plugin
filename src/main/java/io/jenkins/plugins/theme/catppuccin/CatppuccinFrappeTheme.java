package io.jenkins.plugins.theme.catppuccin;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import org.jenkinsci.Symbol;
import org.kohsuke.stapler.DataBoundConstructor;

public class CatppuccinFrappeTheme extends CatppuccinTheme {

    static final String CSS = "catppuccin-frappe.css";

    @DataBoundConstructor
    public CatppuccinFrappeTheme() {
        // Stapler
    }

    @Extension
    @Symbol("catppuccinFrappe")
    public static class DescriptorImpl extends CatppuccinThemeDescriptor {

        @Override
        public String getThemeKey() {
            return "catppuccin-frappe";
        }

        @Override
        public ThemeManagerFactory getInstance() {
            return new CatppuccinFrappeTheme();
        }

        @Override
        public String getThemeCssSuffix() {
            return CSS;
        }

        @NonNull
        @Override
        public String getDisplayName() {
            return "Catppuccin Frappe";
        }
    }
}
