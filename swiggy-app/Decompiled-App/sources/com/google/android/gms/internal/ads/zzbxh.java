package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.rewarded.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbxh extends zzbwm {
    private final String zza;
    private final int zzb;

    public zzbxh(b bVar) {
        this(bVar != null ? bVar.getType() : "", bVar != null ? bVar.getAmount() : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzbwn
    public final int zze() throws RemoteException {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbwn
    public final String zzf() throws RemoteException {
        return this.zza;
    }

    public zzbxh(String str, int i2) {
        this.zza = str;
        this.zzb = i2;
    }
}
