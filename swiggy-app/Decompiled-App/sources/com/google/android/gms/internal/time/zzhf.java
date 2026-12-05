package com.google.android.gms.internal.time;

import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhf {
    public static Object zza(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        c.s(str.concat(" must not be null"));
        return null;
    }

    public static String zzb(String str) {
        if (str.isEmpty()) {
            c.t("identifier must not be empty");
            return null;
        }
        if (!zze(str.charAt(0))) {
            c.t("identifier must start with an ASCII letter: ".concat(str));
            return null;
        }
        for (int i2 = 1; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (!zze(cCharAt) && ((cCharAt < '0' || cCharAt > '9') && cCharAt != '_')) {
                c.t("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
                return null;
            }
        }
        return str;
    }

    public static void zzc(boolean z, String str) {
        if (z) {
            return;
        }
        c.t(str);
    }

    public static void zzd(boolean z, String str) {
        if (z) {
            return;
        }
        e.f(str);
    }

    private static boolean zze(char c2) {
        if (c2 < 'a' || c2 > 'z') {
            return c2 >= 'A' && c2 <= 'Z';
        }
        return true;
    }
}
