package com.amazon.identity.auth.device.authorization;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class ScopesHelper {
    public static String[] getScopesFromString(String str) {
        return str.contains(" ") ? TextUtils.split(str, " ") : TextUtils.split(str, "\\+");
    }

    public static String getScopesString(String[] strArr) {
        return TextUtils.join(" ", strArr);
    }
}
