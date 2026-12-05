package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzeo extends zzdv.zzb {
    private final /* synthetic */ zzdi zzc;
    private final /* synthetic */ zzdv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeo(zzdv zzdvVar, zzdi zzdiVar) {
        super(zzdvVar);
        this.zzc = zzdiVar;
        this.zzd = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzd.zzj;
        c0.i(zzdkVar);
        zzdkVar.getCachedAppInstanceId(this.zzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zzb() {
        this.zzc.zza((Bundle) null);
    }
}
