package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzew extends zzdv.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzdi zzd;
    private final /* synthetic */ zzdv zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(zzdv zzdvVar, String str, zzdi zzdiVar) {
        super(zzdvVar);
        this.zzc = str;
        this.zzd = zzdiVar;
        this.zze = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zze.zzj;
        c0.i(zzdkVar);
        zzdkVar.getMaxUserProperties(this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zzb() {
        this.zzd.zza((Bundle) null);
    }
}
