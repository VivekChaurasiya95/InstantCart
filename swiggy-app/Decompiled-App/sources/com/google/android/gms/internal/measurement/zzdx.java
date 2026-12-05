package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes.dex */
final class zzdx extends zzdv.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ Object zze;
    private final /* synthetic */ boolean zzf;
    private final /* synthetic */ zzdv zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(zzdv zzdvVar, String str, String str2, Object obj, boolean z) {
        super(zzdvVar);
        this.zzc = str;
        this.zzd = str2;
        this.zze = obj;
        this.zzf = z;
        this.zzg = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzg.zzj;
        c0.i(zzdkVar);
        zzdkVar.setUserProperty(this.zzc, this.zzd, new b(this.zze), this.zzf, this.zza);
    }
}
