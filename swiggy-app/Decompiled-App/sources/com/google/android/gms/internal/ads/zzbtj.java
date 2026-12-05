package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbtj extends zzayk implements zzbtl {
    public zzbtj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final boolean zzH() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzh(int i2, int i3, Intent intent) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        parcelZza.writeInt(i3);
        zzaym.zzd(parcelZza, intent);
        zzdb(12, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzi() throws RemoteException {
        zzdb(10, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzk(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzl(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, bundle);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzm() throws RemoteException {
        zzdb(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzo() throws RemoteException {
        zzdb(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzp(int i2, String[] strArr, int[] iArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        parcelZza.writeStringArray(strArr);
        parcelZza.writeIntArray(iArr);
        zzdb(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzq() throws RemoteException {
        zzdb(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzr() throws RemoteException {
        zzdb(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzs(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, bundle);
        Parcel parcelZzda = zzda(6, parcelZza);
        if (parcelZzda.readInt() != 0) {
            bundle.readFromParcel(parcelZzda);
        }
        parcelZzda.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzt() throws RemoteException {
        zzdb(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzu() throws RemoteException {
        zzdb(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzv() throws RemoteException {
        zzdb(14, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzx() throws RemoteException {
        zzdb(9, zza());
    }
}
