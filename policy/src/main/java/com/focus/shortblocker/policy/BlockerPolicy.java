package com.focus.shortblocker.policy;

import java.util.HashSet;
import java.util.Set;

public class BlockerPolicy {
    private final Set<String> blockedPackages;
    private final String ownPackageName;
    private final long cooldownMillis;
    private String lastBlockedPackage;
    private long lastBlockedAtMillis = Long.MIN_VALUE;

    public BlockerPolicy(Set<String> blockedPackages, String ownPackageName, long cooldownMillis) {
        this.blockedPackages = new HashSet<>(blockedPackages);
        this.ownPackageName = ownPackageName;
        this.cooldownMillis = cooldownMillis;
    }

    public boolean shouldBlock(String packageName, boolean blockingEnabled, long nowMillis) {
        if (!blockingEnabled || packageName == null || packageName.isEmpty()) {
            return false;
        }
        if (packageName.equals(ownPackageName) || !blockedPackages.contains(packageName)) {
            return false;
        }
        if (packageName.equals(lastBlockedPackage)
                && nowMillis - lastBlockedAtMillis < cooldownMillis) {
            return false;
        }

        lastBlockedPackage = packageName;
        lastBlockedAtMillis = nowMillis;
        return true;
    }
}
