package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwl extends zzayk implements zzbwn {
    public zzbwl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzbwn
    public final int zze() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        int i2 = parcelZzda.readInt();
        parcelZzda.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbwn
    public final String zzf() throws RemoteException {
        Parcel parcelZzda = zzda(1, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }
}
