package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes4.dex */
final class zznj extends zzmh implements RunnableFuture {
    private volatile zzmx zza;

    public zznj(Callable callable) {
        this.zza = new zzni(this, callable);
    }

    public static zznj zza(Runnable runnable, Object obj) {
        return new zznj(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzmx zzmxVar = this.zza;
        if (zzmxVar != null) {
            zzmxVar.run();
        }
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final String zzc() {
        zzmx zzmxVar = this.zza;
        return zzmxVar != null ? w.D("task=[", zzmxVar.toString(), "]") : super.zzc();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final void zzd() {
        zzmx zzmxVar;
        if (zzn() && (zzmxVar = this.zza) != null) {
            zzmxVar.zze();
        }
        this.zza = null;
    }
}
