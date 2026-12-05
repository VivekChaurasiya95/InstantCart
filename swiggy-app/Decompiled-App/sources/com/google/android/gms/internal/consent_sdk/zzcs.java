package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.os.Looper;
import defpackage.e;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcs {
    public static final Handler zza = new Handler(Looper.getMainLooper());
    public static final Executor zzb = new zzcr("Google consent worker");

    public static void zza() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        e.f("Method must be call on main thread.");
    }
}
