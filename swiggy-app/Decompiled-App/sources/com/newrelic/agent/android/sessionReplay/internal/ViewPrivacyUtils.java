package com.newrelic.agent.android.sessionReplay.internal;

import android.view.View;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewPrivacyUtils {
    private ViewPrivacyUtils() {
    }

    public static String getEffectivePrivacyTag(View view) {
        Object tag = view.getTag();
        if (tag instanceof String) {
            return (String) tag;
        }
        Object tag2 = view.getTag(R.id.newrelic_privacy);
        return tag2 instanceof String ? (String) tag2 : "";
    }

    public static boolean hasBlockedAncestor(View view) {
        while (view != null) {
            if (isBlocked(view)) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    public static boolean isBlocked(View view) {
        return ComposeSessionReplayConstants.PrivacyTags.BLOCK.equals(getEffectivePrivacyTag(view));
    }

    public static boolean isMasked(View view) {
        return ComposeSessionReplayConstants.PrivacyTags.MASK.equals(getEffectivePrivacyTag(view));
    }

    public static boolean isUnmasked(View view) {
        return ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(getEffectivePrivacyTag(view));
    }
}
