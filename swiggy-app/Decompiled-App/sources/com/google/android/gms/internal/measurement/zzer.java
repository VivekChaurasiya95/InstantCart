package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzer extends zzdv.zzb {
    private final /* synthetic */ String zzd;
    private final /* synthetic */ Object zze;
    private final /* synthetic */ zzdv zzh;
    private final /* synthetic */ int zzc = 5;
    private final /* synthetic */ Object zzf = null;
    private final /* synthetic */ Object zzg = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzer(zzdv zzdvVar, boolean z, int i2, String str, Object obj, Object obj2, Object obj3) {
        super(false);
        this.zzd = str;
        this.zze = obj;
        this.zzh = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() throws RemoteException {
        zzdk zzdkVar = this.zzh.zzj;
        c0.i(zzdkVar);
        zzdkVar.logHealthData(this.zzc, this.zzd, new b(this.zze), new b(null), new b(null));
    }
}
