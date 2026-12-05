package com.newrelic.agent.android.util;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: loaded from: classes.dex */
public class ComposeChecker {
    public static boolean isComposeUsed(Context context) {
        try {
            int i2 = ComposeView.f7945l;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
