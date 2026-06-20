package com.focus.shortblocker;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;

import com.focus.shortblocker.policy.BlockerPolicy;

public class BlockAccessibilityService extends AccessibilityService {
    private static final long COOLDOWN_MILLIS = 1200L;

    private BlockerSettings blockerSettings;
    private BlockerPolicy blockerPolicy;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        blockerSettings = new BlockerSettings(this);
        blockerPolicy = new BlockerPolicy(
                blockerSettings.getBlockedPackages(),
                getPackageName(),
                COOLDOWN_MILLIS
        );
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null || event.getPackageName() == null) {
            return;
        }
        ensurePolicy();

        String packageName = event.getPackageName().toString();
        boolean shouldBlock = blockerPolicy.shouldBlock(
                packageName,
                blockerSettings.isBlockingEnabled(),
                System.currentTimeMillis()
        );
        if (!shouldBlock) {
            return;
        }

        blockerSettings.setLastBlockedPackage(packageName);
        performGlobalAction(GLOBAL_ACTION_HOME);
        openBlockedScreen();
    }

    @Override
    public void onInterrupt() {
        // No long-running operation needs cleanup.
    }

    private void ensurePolicy() {
        if (blockerSettings == null || blockerPolicy == null) {
            blockerSettings = new BlockerSettings(this);
            blockerPolicy = new BlockerPolicy(
                    blockerSettings.getBlockedPackages(),
                    getPackageName(),
                    COOLDOWN_MILLIS
            );
        }
    }

    private void openBlockedScreen() {
        Intent intent = new Intent(this, BlockedActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                | Intent.FLAG_ACTIVITY_CLEAR_TOP
                | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }
}
