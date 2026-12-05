package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzfd extends zzdv.zzb {
    private final /* synthetic */ Long zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ String zze;
    private final /* synthetic */ Bundle zzf;
    private final /* synthetic */ boolean zzg;
    private final /* synthetic */ boolean zzh;
    private final /* synthetic */ zzdv zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfd(zzdv zzdvVar, Long l2, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(zzdvVar);
        this.zzc = l2;
        this.zzd = str;
        this.zze = str2;
        this.zzf = bundle;
        this.zzg = z;
        this.zzh = z2;
        this.zzi = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        Long l2 = this.zzc;
        long jLongValue = l2 == null ? this.zza : l2.longValue();
        zzdk zzdkVar = this.zzi.zzj;
        c0.i(zzdkVar);
        zzdkVar.logEvent(this.zzd, this.zze, this.zzf, this.zzg, this.zzh, jLongValue);
    }
}
