package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.v1;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbgb extends zzayk implements zzbgd {
    public zzbgb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final float zze() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final float zzf() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final float zzg() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final v1 zzh() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        v1 v1VarZzb = u1.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return v1VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final com.google.android.gms.dynamic.a zzi() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(4, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final void zzj(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final boolean zzk() throws RemoteException {
        Parcel parcelZzda = zzda(10, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final boolean zzl() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbgd
    public final void zzm(zzbho zzbhoVar) throws RemoteException {
        throw null;
    }
}
