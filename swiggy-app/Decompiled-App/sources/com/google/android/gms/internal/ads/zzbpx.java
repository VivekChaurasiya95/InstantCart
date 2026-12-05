package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.v1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbpx extends zzayk implements IInterface {
    public zzbpx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    public final Bundle zze() throws RemoteException {
        Parcel parcelZzda = zzda(13, zza());
        Bundle bundle = (Bundle) zzaym.zza(parcelZzda, Bundle.CREATOR);
        parcelZzda.recycle();
        return bundle;
    }

    public final v1 zzf() throws RemoteException {
        Parcel parcelZzda = zzda(16, zza());
        v1 v1VarZzb = u1.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return v1VarZzb;
    }

    public final zzbfz zzg() throws RemoteException {
        Parcel parcelZzda = zzda(19, zza());
        zzbfz zzbfzVarZzj = zzbfy.zzj(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbfzVarZzj;
    }

    public final zzbgg zzh() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        zzbgg zzbggVarZzg = zzbgf.zzg(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbggVarZzg;
    }

    public final com.google.android.gms.dynamic.a zzi() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(15, zza()));
    }

    public final com.google.android.gms.dynamic.a zzj() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(20, zza()));
    }

    public final com.google.android.gms.dynamic.a zzk() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(21, zza()));
    }

    public final String zzl() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    public final String zzm() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    public final String zzn() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    public final String zzo() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    public final List zzp() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        ArrayList arrayListZzb = zzaym.zzb(parcelZzda);
        parcelZzda.recycle();
        return arrayListZzb;
    }

    public final void zzq(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(9, parcelZza);
    }

    public final void zzr() throws RemoteException {
        zzdb(8, zza());
    }

    public final void zzs(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(10, parcelZza);
    }

    public final void zzt(com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, com.google.android.gms.dynamic.a aVar3) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, aVar2);
        zzaym.zzf(parcelZza, aVar3);
        zzdb(22, parcelZza);
    }

    public final void zzu(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(14, parcelZza);
    }

    public final boolean zzv() throws RemoteException {
        Parcel parcelZzda = zzda(12, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    public final boolean zzw() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }
}
