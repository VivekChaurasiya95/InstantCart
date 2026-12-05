package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
final class zzed extends zzdv.zzb {
    private final /* synthetic */ Boolean zzc;
    private final /* synthetic */ zzdv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzed(zzdv zzdvVar, Boolean bool) {
        super(zzdvVar);
        this.zzc = bool;
        this.zzd = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        Boolean bool = this.zzc;
        zzdv zzdvVar = this.zzd;
        if (bool != null) {
            zzdk zzdkVar = zzdvVar.zzj;
            c0.i(zzdkVar);
            zzdkVar.setMeasurementEnabled(this.zzc.booleanValue(), this.zza);
        } else {
            zzdk zzdkVar2 = zzdvVar.zzj;
            c0.i(zzdkVar2);
            zzdkVar2.clearMeasurementEnabled(this.zza);
        }
    }
}
