package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbfv;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbhn;
import com.google.android.gms.internal.ads.zzbht;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends zzayk implements g0 {
    public f0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void Y(o2 o2Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, o2Var);
        zzdb(2, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void m(zzbfv zzbfvVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzbfvVar);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void x(String str, zzbhn zzbhnVar, zzbhk zzbhkVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, zzbhnVar);
        zzaym.zzf(parcelZza, zzbhkVar);
        zzdb(5, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void y0(zzbht zzbhtVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbhtVar);
        zzdb(10, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final e0 zze() throws RemoteException {
        e0 d0Var;
        Parcel parcelZzda = zzda(1, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            d0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            d0Var = iInterfaceQueryLocalInterface instanceof e0 ? (e0) iInterfaceQueryLocalInterface : new d0(strongBinder, "com.google.android.gms.ads.internal.client.IAdLoader");
        }
        parcelZzda.recycle();
        return d0Var;
    }
}
