package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzfe extends zzdv.zzb {
    private final /* synthetic */ zzdv.zzd zzc;
    private final /* synthetic */ zzdv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfe(zzdv zzdvVar, zzdv.zzd zzdVar) {
        super(zzdvVar);
        this.zzc = zzdVar;
        this.zzd = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzd.zzj;
        c0.i(zzdkVar);
        zzdkVar.unregisterOnMeasurementEventListener(this.zzc);
    }
}
