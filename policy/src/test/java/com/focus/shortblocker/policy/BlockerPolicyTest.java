package com.focus.shortblocker.policy;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BlockerPolicyTest {
    private static final String OWN_PACKAGE = "com.focus.shortblocker";
    private static final String DOUYIN = "com.ss.android.ugc.aweme";
    private static final String KUAISHOU = "com.smile.gifmaker";

    @Test
    public void blocksConfiguredShortVideoAppsWhenEnabled() {
        BlockerPolicy policy = new BlockerPolicy(
                new HashSet<>(Arrays.asList(DOUYIN, KUAISHOU)),
                OWN_PACKAGE,
                1000L
        );

        assertTrue(policy.shouldBlock(DOUYIN, true, 10_000L));
        assertTrue(policy.shouldBlock(KUAISHOU, true, 12_000L));
    }

    @Test
    public void doesNotBlockWhenDisabledOrPackageIsNotConfigured() {
        BlockerPolicy policy = new BlockerPolicy(
                new HashSet<>(Arrays.asList(DOUYIN, KUAISHOU)),
                OWN_PACKAGE,
                1000L
        );

        assertFalse(policy.shouldBlock(DOUYIN, false, 10_000L));
        assertFalse(policy.shouldBlock("com.example.reader", true, 10_000L));
    }

    @Test
    public void neverBlocksOwnPackage() {
        BlockerPolicy policy = new BlockerPolicy(
                new HashSet<>(Arrays.asList(OWN_PACKAGE, DOUYIN)),
                OWN_PACKAGE,
                1000L
        );

        assertFalse(policy.shouldBlock(OWN_PACKAGE, true, 10_000L));
    }

    @Test
    public void suppressesRepeatedBlocksWithinCooldown() {
        BlockerPolicy policy = new BlockerPolicy(
                new HashSet<>(Arrays.asList(DOUYIN)),
                OWN_PACKAGE,
                1000L
        );

        assertTrue(policy.shouldBlock(DOUYIN, true, 10_000L));
        assertFalse(policy.shouldBlock(DOUYIN, true, 10_500L));
        assertTrue(policy.shouldBlock(DOUYIN, true, 11_100L));
    }
}
