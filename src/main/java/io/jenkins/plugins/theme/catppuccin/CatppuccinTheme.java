package io.jenkins.plugins.theme.catppuccin;

import hudson.PluginWrapper;
import hudson.Util;
import io.jenkins.plugins.thememanager.Theme;
import io.jenkins.plugins.thememanager.ThemeManagerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jenkins.model.Jenkins;

public abstract class CatppuccinTheme extends ThemeManagerFactory {

    private static final Map<String, String> cssVersions = new ConcurrentHashMap<>();

    @Override
    public Theme getTheme() {
        return Theme.builder().withCssUrl(getCssUrl()).build();
    }

    @Override
    public String getCssUrl() {
        return super.getCssUrl() + "?v=" + cssVersion();
    }

    private String cssVersion() {
        String cssFile = getDescriptor().getThemeCssSuffix();
        return cssVersions.computeIfAbsent(cssFile, CatppuccinTheme::computeCssVersion);
    }

    private static String computeCssVersion(String cssFile) {
        PluginWrapper plugin = Jenkins.get().getPluginManager().getPlugin("catppuccin-theme");
        if (plugin == null) {
            return "0";
        }
        try (InputStream in =
                plugin.baseResourceURL.toURI().resolve(cssFile).toURL().openStream()) {
            return Util.getDigestOf(in).substring(0, 16);
        } catch (IOException | URISyntaxException | IllegalArgumentException e) {
            return Util.getDigestOf(plugin.getVersion()).substring(0, 16);
        }
    }
}
