package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbyt extends zzayk implements zzbyv {
    public zzbyt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final com.google.android.gms.dynamic.a zze(com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, String str, com.google.android.gms.dynamic.a aVar3) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, aVar2);
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, aVar3);
        return androidx.compose.ui.unit.a.d(zzda(11, parcelZza));
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzf(com.google.android.gms.dynamic.a aVar, zzbyz zzbyzVar, zzbys zzbysVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzbyzVar);
        zzaym.zzf(parcelZza, zzbysVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzg(zzbud zzbudVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzh(List list, com.google.android.gms.dynamic.a aVar, zzbua zzbuaVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzi(List list, com.google.android.gms.dynamic.a aVar, zzbua zzbuaVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzj(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzk(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzl(List list, com.google.android.gms.dynamic.a aVar, zzbua zzbuaVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyv
    public final void zzm(List list, com.google.android.gms.dynamic.a aVar, zzbua zzbuaVar) throws RemoteException {
        throw null;
    }
}
