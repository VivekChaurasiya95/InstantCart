package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzfc extends zzdv.zzb {
    private final /* synthetic */ Intent zzc;
    private final /* synthetic */ zzdv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfc(zzdv zzdvVar, Intent intent) {
        super(zzdvVar);
        this.zzc = intent;
        this.zzd = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzd.zzj;
        c0.i(zzdkVar);
        zzdkVar.setSgtmDebugInfo(this.zzc);
    }
}
