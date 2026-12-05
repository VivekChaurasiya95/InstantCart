package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzei extends zzdv.zzb {
    private final /* synthetic */ zzdv zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzei(zzdv zzdvVar) {
        super(zzdvVar);
        this.zzc = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzc.zzj;
        c0.i(zzdkVar);
        zzdkVar.resetAnalyticsData(this.zza);
    }
}
