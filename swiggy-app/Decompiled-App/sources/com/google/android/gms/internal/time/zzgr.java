package com.google.android.gms.internal.time;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
enum zzgr {
    BOOLEAN,
    STRING,
    LONG,
    DOUBLE;

    public static /* bridge */ /* synthetic */ zzgr zza(Object obj) {
        if (obj instanceof String) {
            return STRING;
        }
        if (obj instanceof Boolean) {
            return BOOLEAN;
        }
        if (obj instanceof Long) {
            return LONG;
        }
        if (obj instanceof Double) {
            return DOUBLE;
        }
        a.d("invalid tag type: ".concat(String.valueOf(obj.getClass())));
        return null;
    }
}
