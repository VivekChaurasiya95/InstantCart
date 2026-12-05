package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbge extends zzayk implements zzbgg {
    public zzbge(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final double zzb() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        double d2 = parcelZzda.readDouble();
        parcelZzda.recycle();
        return d2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final int zzc() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        int i2 = parcelZzda.readInt();
        parcelZzda.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final int zzd() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        int i2 = parcelZzda.readInt();
        parcelZzda.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final Uri zze() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        Uri uri = (Uri) zzaym.zza(parcelZzda, Uri.CREATOR);
        parcelZzda.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbgg
    public final com.google.android.gms.dynamic.a zzf() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(1, zza()));
    }
}
