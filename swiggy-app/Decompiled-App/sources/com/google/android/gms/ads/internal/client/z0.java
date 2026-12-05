package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzblu;
import com.google.android.gms.internal.ads.zzbph;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends zzayk implements a1 {
    public z0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void B(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzdb(18, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void h(c2 c2Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, c2Var);
        zzdb(12, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void p(com.google.android.gms.dynamic.b bVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(null);
        zzaym.zzf(parcelZza, bVar);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void t0(zzbph zzbphVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbphVar);
        zzdb(11, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final float zze() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        float f2 = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f2;
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final List zzg() throws RemoteException {
        Parcel parcelZzda = zzda(13, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzda.createTypedArrayList(zzblu.CREATOR);
        parcelZzda.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final void zzk() throws RemoteException {
        zzdb(1, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.a1
    public final boolean zzv() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }
}
