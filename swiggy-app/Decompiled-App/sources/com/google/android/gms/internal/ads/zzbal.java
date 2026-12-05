package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.r1;
import com.google.android.gms.ads.internal.client.s1;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbal extends zzayk implements zzban {
    public zzbal(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final j0 zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final s1 zzf() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        s1 s1VarD = r1.d(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return s1VarD;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final String zzg() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzh(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzaym.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzi(n1 n1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, n1Var);
        zzdb(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzj(com.google.android.gms.dynamic.a aVar, zzbau zzbauVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbauVar);
        zzdb(4, parcelZza);
    }
}
