package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbbx {
    final /* synthetic */ zzbbz zza;
    private final byte[] zzb;
    private int zzc;

    public /* synthetic */ zzbbx(zzbbz zzbbzVar, byte[] bArr, zzbby zzbbyVar) {
        this.zza = zzbbzVar;
        this.zzb = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzd() {
        try {
            zzbbz zzbbzVar = this.zza;
            if (zzbbzVar.zzb) {
                zzbbzVar.zza.zzj(this.zzb);
                zzbbzVar.zza.zzi(0);
                zzbbzVar.zza.zzg(this.zzc);
                zzbbzVar.zza.zzh(null);
                zzbbzVar.zza.zzf();
            }
        } catch (RemoteException e2) {
            if (e.h(3)) {
                LogInstrumentation.d("Ads", "Clearcut log failed", e2);
            }
        }
    }

    public final zzbbx zza(int i2) {
        this.zzc = i2;
        return this;
    }

    public final synchronized void zzc() {
        this.zza.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbbw
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd();
            }
        });
    }
}
