package com.google.android.gms.internal.consent_sdk;

import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdq {
    public static Object zza(Object obj) {
        if (obj != null) {
            return obj;
        }
        c.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public static void zzb(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        e.f(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}
