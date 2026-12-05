package com.google.android.gms.internal.gtm;

import android.os.Looper;
import com.google.android.gms.analytics.n;

/* JADX INFO: loaded from: classes4.dex */
final class zzcx implements Runnable {
    final /* synthetic */ zzcy zza;

    public zzcx(zzcy zzcyVar) {
        this.zza = zzcyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        zzcy zzcyVar = this.zza;
        if (looperMyLooper == mainLooper) {
            n nVarZzd = zzcyVar.zzb.zzd();
            nVarZzd.getClass();
            nVarZzd.f20311c.submit(this);
        } else {
            boolean zZzh = zzcyVar.zzh();
            zzcyVar.zzd = 0L;
            if (zZzh) {
                this.zza.zza();
            }
        }
    }
}
