package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.v1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbpy extends zzayk implements zzbqa {
    public zzbpy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final boolean zzA() throws RemoteException {
        Parcel parcelZzda = zzda(18, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final boolean zzB() throws RemoteException {
        Parcel parcelZzda = zzda(17, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final double zze() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        double d2 = parcelZzda.readDouble();
        parcelZzda.recycle();
        return d2;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final float zzf() throws RemoteException {
        Parcel parcelZzda = zzda(23, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final float zzg() throws RemoteException {
        Parcel parcelZzda = zzda(25, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final float zzh() throws RemoteException {
        Parcel parcelZzda = zzda(24, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final Bundle zzi() throws RemoteException {
        Parcel parcelZzda = zzda(16, zza());
        Bundle bundle = (Bundle) zzaym.zza(parcelZzda, Bundle.CREATOR);
        parcelZzda.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final v1 zzj() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        v1 v1VarZzb = u1.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return v1VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final zzbfz zzk() throws RemoteException {
        Parcel parcelZzda = zzda(12, zza());
        zzbfz zzbfzVarZzj = zzbfy.zzj(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbfzVarZzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final zzbgg zzl() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        zzbgg zzbggVarZzg = zzbgf.zzg(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbggVarZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final com.google.android.gms.dynamic.a zzm() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(13, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final com.google.android.gms.dynamic.a zzn() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(14, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final com.google.android.gms.dynamic.a zzo() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(15, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzp() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzq() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzr() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzs() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzt() throws RemoteException {
        Parcel parcelZzda = zzda(10, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzu() throws RemoteException {
        Parcel parcelZzda = zzda(9, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final List zzv() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        ArrayList arrayListZzb = zzaym.zzb(parcelZzda);
        parcelZzda.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzw(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzx() throws RemoteException {
        zzdb(19, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzy(com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, com.google.android.gms.dynamic.a aVar3) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, aVar2);
        zzaym.zzf(parcelZza, aVar3);
        zzdb(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzz(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(22, parcelZza);
    }
}
