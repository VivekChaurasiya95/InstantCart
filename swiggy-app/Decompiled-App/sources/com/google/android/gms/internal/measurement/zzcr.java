package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.dynamite.f;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcr {
    private static final ThreadLocal<Boolean> zza = new zzcu();

    public static SharedPreferences zza(Context context, String str, int i2, zzcm zzcmVar) {
        zzcq zzcqVar = zzcf.zza().zza(str, zzcmVar, zzcj.SHARED_PREFS_TYPE).equals("") ? new zzcq() : null;
        if (zzcqVar != null) {
            return zzcqVar;
        }
        ThreadLocal<Boolean> threadLocal = zza;
        f.K(threadLocal.get().booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            return context.getSharedPreferences(str, 0);
        } finally {
            zza.set(Boolean.TRUE);
        }
    }
}
