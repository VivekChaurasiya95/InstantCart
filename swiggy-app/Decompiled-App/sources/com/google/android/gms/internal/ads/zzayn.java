package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzayn extends zzayk implements zzayp {
    public zzayn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzayp
    public final void zze(com.google.android.gms.dynamic.a aVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        parcelZza.writeString("GMA_SDK");
        zzdb(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzayp
    public final void zzf() throws RemoteException {
        zzdb(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzayp
    public final void zzg(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzdb(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzayp
    public final void zzh(int[] iArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeIntArray(null);
        zzdb(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzayp
    public final void zzi(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(0);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzayp
    public final void zzj(byte[] bArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeByteArray(bArr);
        zzdb(5, parcelZza);
    }
}
