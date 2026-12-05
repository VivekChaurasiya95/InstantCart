package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzfj extends zzdv.zzb {
    private final /* synthetic */ Activity zzc;
    private final /* synthetic */ zzdi zzd;
    private final /* synthetic */ zzdv.zzc zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfj(zzdv.zzc zzcVar, Activity activity, zzdi zzdiVar) {
        super(zzdv.this);
        this.zzc = activity;
        this.zzd = zzdiVar;
        this.zze = zzcVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = zzdv.this.zzj;
        c0.i(zzdkVar);
        zzdkVar.onActivitySaveInstanceState(new b(this.zzc), this.zzd, this.zzb);
    }
}
