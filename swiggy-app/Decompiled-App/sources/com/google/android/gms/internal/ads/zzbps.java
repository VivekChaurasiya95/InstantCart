package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbps extends zzayk implements zzbpu {
    public zzbps(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final com.google.android.gms.dynamic.a zze() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(1, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbpu
    public final boolean zzf() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }
}
