package com.google.mlkit.genai.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class GenAiUtils {
    private GenAiUtils() {
    }

    public static boolean isAiCoreCompatible(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.aicore", 0).versionCode >= 193575;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
