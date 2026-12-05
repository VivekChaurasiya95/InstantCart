package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbdo extends zzayk implements zzbdq {
    public zzbdo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbdq
    public final void zze(zzbdn zzbdnVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbdnVar);
        zzdb(1, parcelZza);
    }
}
