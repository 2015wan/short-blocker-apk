package com.focus.shortblocker;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class BlockerSettings {
    public static final String DOUYIN_PACKAGE = "com.ss.android.ugc.aweme";
    public static final String KUAISHOU_PACKAGE = "com.smile.gifmaker";

    private static final String PREFS_NAME = "blocker_settings";
    private static final String KEY_BLOCKING_ENABLED = "blocking_enabled";
    private static final String KEY_LAST_BLOCKED_PACKAGE = "last_blocked_package";

    private final SharedPreferences preferences;

    public BlockerSettings(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isBlockingEnabled() {
        return preferences.getBoolean(KEY_BLOCKING_ENABLED, false);
    }

    public void setBlockingEnabled(boolean enabled) {
        preferences.edit().putBoolean(KEY_BLOCKING_ENABLED, enabled).apply();
    }

    public Set<String> getBlockedPackages() {
        return new HashSet<>(Arrays.asList(DOUYIN_PACKAGE, KUAISHOU_PACKAGE));
    }

    public String getLastBlockedPackage() {
        return preferences.getString(KEY_LAST_BLOCKED_PACKAGE, "");
    }

    public void setLastBlockedPackage(String packageName) {
        preferences.edit().putString(KEY_LAST_BLOCKED_PACKAGE, packageName).apply();
    }
}
