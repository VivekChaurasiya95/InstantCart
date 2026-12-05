package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzdz extends zzdv.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ Bundle zze;
    private final /* synthetic */ zzdv zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdz(zzdv zzdvVar, String str, String str2, Bundle bundle) {
        super(zzdvVar);
        this.zzc = str;
        this.zzd = str2;
        this.zze = bundle;
        this.zzf = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzf.zzj;
        c0.i(zzdkVar);
        zzdkVar.clearConditionalUserProperty(this.zzc, this.zzd, this.zze);
    }
}
